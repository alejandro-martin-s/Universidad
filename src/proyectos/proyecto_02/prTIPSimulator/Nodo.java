package proyectos.proyecto_02.prTIPSimulator;

import java.util.*;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

import static proyectos.hebras.Hebras.log;

/**
 * Clase Nodo que implementa el comportamiento de un nodo en el protocolo TIP.
 * 
 * El protocolo TIP (Tree Identify Protocol) establece relaciones padre-hijo
 * entre nodos para formar un árbol de expansión con un único líder/raíz.
 * 
 * Estados del nodo:
 * 0. esperoReq: Recibiendo peticiones req de vecinos
 * 1. envioAck: Enviando confirmaciones a los que enviaron req
 * 2. envioReq: Enviando req al único vecino del que no es padre
 * 3. esperoAck: Esperando confirmación (si recibe req -> contención)
 * 4. contencion: Resolviendo contención con tirada de moneda
 * 5. finalizacion: Terminado (líder o no líder)
 */
public class Nodo implements Runnable {
    private final int id;
    private final int numVecinos;
    
    // Canales de salida hacia cada vecino (indexados por idLocal del vecino)
    private final List<BlockingQueue<Mensaje>> canalesSalida;
    
    // Cola unificada de entrada (todos los mensajes llegan aquí)
    private final BlockingQueue<MensajeExtendido> colaEntrada;
    
    // Conjunto de vecinos de los que NO hemos recibido req aún
    private final Set<Integer> vecinosSinReq;
    
    // Lista de vecinos que nos enviaron req (debemos enviarles ack)
    private final List<Integer> vecinosQueEnviaronReq;
    
    // Estado actual del nodo
    private Estado estado;
    
    // Posible padre (el único vecino al que enviamos req)
    private int posiblePadre = -1;
    
    // Indica si este nodo es el líder
    private boolean esLider = false;
    
    // Listeners para notificar eventos
    private final List<TipListener> listeners = new ArrayList<>();

    /**
     * Constructor del nodo (versión sin Panel, como la de la profesora).
     * @param id Identificador del nodo
     * @param cVecinos Lista de canales: pares (entrada, salida) para cada vecino
     */
    public Nodo(int id, BlockingQueue<Mensaje>... cVecinos) {
        this.id = id;
        this.numVecinos = cVecinos.length / 2;
        this.canalesSalida = new ArrayList<>();
        this.colaEntrada = new ArrayBlockingQueue<>(numVecinos * 2);
        this.vecinosSinReq = new HashSet<>();
        this.vecinosQueEnviaronReq = new ArrayList<>();
        
        // Procesar canales: cada par (entrada, salida) corresponde a un vecino
        for (int i = 0; i < cVecinos.length; i += 2) {
            int idVecino = i / 2;
            BlockingQueue<Mensaje> canalEntrada = cVecinos[i];
            BlockingQueue<Mensaje> canalSalida = cVecinos[i + 1];
            
            canalesSalida.add(canalSalida);
            vecinosSinReq.add(idVecino);
            
            // Crear hebra multiplexora para este canal de entrada
            Multiplexora.multiplexor(idVecino, canalEntrada, colaEntrada);
        }
        
        // Estado inicial
        if (numVecinos == 1) {
            // Si solo tiene un vecino, empieza directamente en envioReq
            estado = Estado.envioReq;
        } else {
            estado = Estado.esperoReq;
        }
        
        log("Nodo " + id + " creado con " + numVecinos + " vecinos. Estado inicial: " + estado);
    }

    /**
     * Añade un listener para recibir notificaciones de eventos.
     * Método con nombre alternativo (como en la implementación de la profesora).
     */
    public void add(TipListener listener) {
        this.listeners.add(listener);
    }

    /**
     * Añade un listener para recibir notificaciones de eventos.
     */
    public void addListener(TipListener listener) {
        this.listeners.add(listener);
    }

    /**
     * Notifica a los listeners que se envió un mensaje.
     */
    private void notifyMensajeEnviado(Mensaje mensaje, int emisor) {
        for (TipListener listener : listeners) {
            listener.mensajeEnviado(mensaje, emisor);
        }
    }

    /**
     * Notifica a los listeners que se recibió un mensaje.
     */
    private void notifyMensajeRecibido(Mensaje mensaje, int receptor) {
        for (TipListener listener : listeners) {
            listener.mensajeRecibido(mensaje, receptor);
        }
    }

    /**
     * Notifica a los listeners de un cambio de estado.
     */
    private void notifyCambioEstado(Estado estado, int nodo) {
        for (TipListener listener : listeners) {
            listener.cambioEstado(estado, nodo);
        }
    }

    /**
     * Cambia el estado del nodo y notifica.
     */
    private void cambiarEstado(Estado nuevoEstado) {
        this.estado = nuevoEstado;
        log("Nodo " + id + " -> Estado: " + estado);
        notifyCambioEstado(estado, id);
    }

    /**
     * Envía un mensaje a un vecino específico.
     */
    private void enviar(int idVecino, TipoMensaje tipo) {
        try {
            Mensaje msg = new Mensaje(tipo, id);
            canalesSalida.get(idVecino).put(msg);
            log("Nodo " + id + " envía " + tipo + " a vecino " + idVecino);
            notifyMensajeEnviado(msg, id);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Recibe un mensaje de la cola de entrada.
     */
    private MensajeExtendido recibir() throws InterruptedException {
        MensajeExtendido msgExt = colaEntrada.take();
        log("Nodo " + id + " recibe " + msgExt.mensaje().tipo() + " de vecino " + msgExt.idVecino());
        notifyMensajeRecibido(msgExt.mensaje(), id);
        return msgExt;
    }

    /**
     * Pequeña pausa para visualización.
     */
    private void sleep(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Implementación del protocolo TIP.
     */
    @Override
    public void run() {
        try {
            // Estado 0: Esperar req hasta que solo quede un vecino sin enviar
            while (estado == Estado.esperoReq) {
                MensajeExtendido msgExt = recibir();
                
                if (msgExt.mensaje().tipo() == TipoMensaje.req) {
                    int vecinoOrigen = msgExt.idVecino();
                    vecinosSinReq.remove(vecinoOrigen);
                    vecinosQueEnviaronReq.add(vecinoOrigen);
                    
                    // Si solo queda un vecino sin enviar req, pasamos al estado 1
                    if (vecinosSinReq.size() == 1) {
                        cambiarEstado(Estado.envioAck);
                    }
                }
            }
            
            sleep(100);
            
            // Estado 1: Enviar ack a todos los que enviaron req
            if (estado == Estado.envioAck) {
                for (int vecino : vecinosQueEnviaronReq) {
                    enviar(vecino, TipoMensaje.ack);
                    sleep(50);
                }
                cambiarEstado(Estado.envioReq);
            }
            
            sleep(100);
            
            // Estado 2: Enviar req al único vecino que no nos envió req
            if (estado == Estado.envioReq) {
                if (!vecinosSinReq.isEmpty()) {
                    posiblePadre = vecinosSinReq.iterator().next();
                    enviar(posiblePadre, TipoMensaje.req);
                    cambiarEstado(Estado.esperoAck);
                } else {
                    // Si todos enviaron req, somos el líder
                    esLider = true;
                    cambiarEstado(Estado.finalizacion);
                }
            }
            
            // Estado 3: Esperar ack o detectar contención
            while (estado == Estado.esperoAck) {
                MensajeExtendido msgExt = recibir();
                
                if (msgExt.mensaje().tipo() == TipoMensaje.ack) {
                    // Recibimos confirmación, terminamos
                    esLider = false;
                    cambiarEstado(Estado.finalizacion);
                } else if (msgExt.mensaje().tipo() == TipoMensaje.req) {
                    // Contención: ambos enviamos req al mismo tiempo
                    log("Nodo " + id + ": ¡CONTENCIÓN detectada!");
                    cambiarEstado(Estado.contencion);
                }
            }
            
            // Estado 4: Resolver contención con tirada de moneda
            Random random = new Random();
            while (estado == Estado.contencion) {
                sleep(100);
                
                // Tirar moneda
                boolean miResultado = random.nextBoolean();
                TipoMensaje miTirada = miResultado ? TipoMensaje.cara : TipoMensaje.cruz;
                
                // Enviar resultado al otro nodo
                enviar(posiblePadre, miTirada);
                
                // Recibir resultado del otro nodo
                MensajeExtendido msgExt = recibir();
                TipoMensaje suTirada = msgExt.mensaje().tipo();
                
                log("Nodo " + id + ": Mi tirada=" + miTirada + ", Su tirada=" + suTirada);
                
                // Si los resultados son diferentes, se resuelve la contención
                if (miTirada != suTirada) {
                    if (miTirada == TipoMensaje.cruz) {
                        // Cruz gana: soy el líder
                        esLider = true;
                        log("Nodo " + id + ": Gané la contención, soy el LÍDER");
                    } else {
                        // Cara pierde: el otro es el líder
                        esLider = false;
                        log("Nodo " + id + ": Perdí la contención");
                    }
                    cambiarEstado(Estado.finalizacion);
                } else {
                    log("Nodo " + id + ": Empate, reintentando...");
                }
            }
            
            // Estado 5: Finalización
            if (esLider) {
                cambiarEstado(Estado.soyLider);
                log("*** NODO " + id + " ES EL LÍDER ***");
            } else {
                cambiarEstado(Estado.noSoyLider);
                log("Nodo " + id + " ha terminado (no es líder)");
            }
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log("Nodo " + id + " interrumpido");
        }
    }

    /**
     * @return true si este nodo es el líder
     */
    public boolean esLider() {
        return esLider;
    }

    /**
     * @return el identificador del nodo
     */
    public int getId() {
        return id;
    }
}
