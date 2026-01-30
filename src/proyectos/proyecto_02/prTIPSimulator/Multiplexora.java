package proyectos.proyecto_02.prTIPSimulator;

import java.util.concurrent.BlockingQueue;

/**
 * Clase que proporciona funcionalidad para crear hebras multiplexoras.
 * 
 * Las hebras multiplexoras encaminan mensajes desde los canales de entrada
 * de cada vecino hacia una única cola de entrada del nodo.
 */
public class Multiplexora {

    /**
     * Crea una hebra multiplexora que encamina mensajes de un canal de vecino
     * a la cola de entrada unificada del nodo.
     * 
     * @param idVecino Identificador local del vecino (para marcar de dónde viene el mensaje)
     * @param canalEntrada Canal de entrada desde el vecino
     * @param colaUnificada Cola de entrada unificada del nodo
     * @return La hebra multiplexora creada y arrancada
     */
    public static Thread multiplexor(int idVecino, 
                                     BlockingQueue<Mensaje> canalEntrada,
                                     BlockingQueue<MensajeExtendido> colaUnificada) {
        Thread t = new Thread(() -> {
            while (true) {
                try {
                    // Tomar mensaje del canal del vecino
                    Mensaje msg = canalEntrada.take();
                    // Envolver con información del vecino y poner en cola unificada
                    colaUnificada.put(new MensajeExtendido(msg, idVecino));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        });
        t.setDaemon(true);
        t.setName("Multiplexor-" + idVecino);
        t.start();
        return t;
    }
}
