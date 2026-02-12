package REPASO_EXAMEN;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║  TEMA 5: EJECUTORES, CALLABLE, FUTURE Y BLOCKINGQUEUE                     ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║  Conceptos: ExecutorService, Executors, Callable<V>, Future<V>,            ║
 * ║  BlockingQueue, hebras demonio, Multiplexora                              ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║  Fuente: matrices/Tarea+Principal, agentes/Principal, TIP/Multiplexora    ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */

import java.util.*;
import java.util.concurrent.*;

public class T5_Ejecutores_Callable {

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ SECCIÓN 1: ExecutorService + Callable + Future                        ║
    // ║ (Patrón: Procesamiento de matriz grande por bloques)                 ║
    // ║                                                                       ║
    // ║ CUÁNDO USAR:                                                          ║
    // ║ - Dividir trabajo grande en tareas independientes                     ║
    // ║ - Ejecutar tareas en paralelo con pool de hilos                       ║
    // ║ - Recoger resultados de cada tarea                                    ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    /**
     * CALLABLE<V> vs RUNNABLE:
     * 
     * Runnable:  void run()    → NO devuelve resultado, NO lanza excepciones
     * Callable:  V call()      → SÍ devuelve resultado, SÍ lanza excepciones
     * 
     * PATRÓN:
     *   class MiTarea implements Callable<Integer> {
     *       @Override
     *       public Integer call() throws Exception {
     *           // hacer trabajo pesado
     *           return resultado;
     *       }
     *   }
     */
    static class TareaMaximo implements Callable<Integer> {
        private final List<int[]> filas; // Bloque de filas a procesar

        public TareaMaximo(List<int[]> filas) {
            this.filas = filas; // Cada tarea recibe su bloque
        }

        @Override
        public Integer call() throws Exception {
            int maximo = Integer.MIN_VALUE;
            for (int[] fila : filas) {
                for (int valor : fila) {
                    if (valor > maximo) maximo = valor;
                }
            }
            return maximo; // ← Devuelve resultado al Future
        }
    }

    /**
     * PATRÓN COMPLETO: Dividir trabajo → Ejecutar en paralelo → Recoger resultados
     * 
     * 1. Crear ExecutorService con pool de hilos fijo
     * 2. Dividir datos en bloques
     * 3. submit(tarea) → devuelve Future<T>
     * 4. future.get() → bloquea hasta tener resultado
     * 5. Combinar resultados parciales
     * 6. shutdown() → liberar recursos
     */
    static void demostrarExecutorCallableFuture() throws Exception {
        System.out.println("═══ EXECUTOR + CALLABLE + FUTURE ═══");

        // Generar matriz de ejemplo
        Random r = new Random();
        int FILAS = 1000, COLS = 100;
        int[][] matriz = new int[FILAS][COLS];
        for (int i = 0; i < FILAS; i++)
            for (int j = 0; j < COLS; j++)
                matriz[i][j] = r.nextInt(1_000_000);

        // ═══ PASO 1: Crear pool de hilos ═══
        int NUM_HILOS = Runtime.getRuntime().availableProcessors();
        ExecutorService executor = Executors.newFixedThreadPool(NUM_HILOS);
        // Alternativas:
        // Executors.newCachedThreadPool()    → Crea hilos según demanda
        // Executors.newSingleThreadExecutor() → Un solo hilo

        // ═══ PASO 2: Dividir trabajo en bloques ═══
        int TAM_BLOQUE = 100; // 100 filas por tarea
        List<Future<Integer>> futuros = new ArrayList<>();

        for (int i = 0; i < FILAS; i += TAM_BLOQUE) {
            int fin = Math.min(i + TAM_BLOQUE, FILAS);
            List<int[]> bloque = new ArrayList<>();
            for (int f = i; f < fin; f++) {
                bloque.add(matriz[f]);
            }

            // ═══ PASO 3: Enviar tarea al executor ═══
            Future<Integer> futuro = executor.submit(new TareaMaximo(bloque));
            futuros.add(futuro);
        }

        // ═══ PASO 4: Recoger resultados ═══
        int maximoGlobal = Integer.MIN_VALUE;
        for (Future<Integer> f : futuros) {
            int resultado = f.get(); // ← BLOQUEA hasta que la tarea termine
            if (resultado > maximoGlobal) maximoGlobal = resultado;
        }

        System.out.println("Máximo global: " + maximoGlobal);
        System.out.println("Hilos usados: " + NUM_HILOS);
        System.out.println("Tareas creadas: " + futuros.size());

        // ═══ PASO 5: SIEMPRE cerrar el executor ═══
        executor.shutdown(); // No acepta más tareas, espera a que terminen las actuales
        // executor.shutdownNow(); // Intenta cancelar tareas en ejecución
    }

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ SECCIÓN 2: ExecutorService con Runnable (sin resultado)               ║
    // ║ (Patrón: Agentes concurrentes en cuadrícula)                         ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    /**
     * executor.execute(Runnable) → Para tareas que NO devuelven resultado
     * executor.submit(Callable)  → Para tareas que SÍ devuelven resultado
     */
    static void demostrarExecutorConRunnable() {
        System.out.println("\n═══ EXECUTOR CON RUNNABLE ═══");

        int NUM_AGENTES = 4;
        ExecutorService executor = Executors.newFixedThreadPool(NUM_AGENTES);

        for (int i = 1; i <= NUM_AGENTES; i++) {
            int id = i;
            // execute() → para Runnable (sin retorno)
            executor.execute(() -> {
                System.out.println("[Agente " + id + "] ejecutándose en " +
                    Thread.currentThread().getName());
                try { Thread.sleep(500); }
                catch (InterruptedException e) { Thread.currentThread().interrupt(); }
                System.out.println("[Agente " + id + "] terminado");
            });
        }

        executor.shutdown();
    }

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ SECCIÓN 3: BlockingQueue - Comunicación entre hebras                  ║
    // ║ (Patrón: Canales del protocolo TIP)                                  ║
    // ║                                                                       ║
    // ║ take() → bloquea si la cola está VACÍA                                ║
    // ║ put()  → bloquea si la cola está LLENA                                ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    /**
     * BLOCKINGQUEUE: Cola thread-safe con bloqueo.
     * 
     * Productores → put(elemento) → [cola] → take() → Consumidores
     * 
     * Si la cola está llena: put() se BLOQUEA
     * Si la cola está vacía: take() se BLOQUEA
     * 
     * NO necesitas synchronized/wait/notify: la cola se encarga.
     */
    static void demostrarBlockingQueue() throws InterruptedException {
        System.out.println("\n═══ BLOCKING QUEUE ═══");

        // Crear cola con capacidad 1 (como en el protocolo TIP)
        BlockingQueue<String> canal = new ArrayBlockingQueue<>(1);

        // Productor
        Thread productor = new Thread(() -> {
            try {
                System.out.println("[Productor] Enviando mensaje...");
                canal.put("Hola desde productor"); // Se bloquea si cola llena
                System.out.println("[Productor] Mensaje enviado");
            } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        });

        // Consumidor
        Thread consumidor = new Thread(() -> {
            try {
                Thread.sleep(500); // Esperar un poco
                System.out.println("[Consumidor] Esperando mensaje...");
                String msg = canal.take(); // Se bloquea si cola vacía
                System.out.println("[Consumidor] Recibido: " + msg);
            } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        });

        productor.start();
        consumidor.start();
        productor.join();
        consumidor.join();
    }

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ SECCIÓN 4: MULTIPLEXORA (Patrón del protocolo TIP)                    ║
    // ║                                                                       ║
    // ║ Problema: Un nodo recibe mensajes de VARIOS canales.                  ║
    // ║ Solución: Hebras demonio leen de cada canal y ponen en cola única.     ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    /**
     * MULTIPLEXORA: Lee de N colas de entrada → unifica en 1 cola central.
     * 
     * Canal A ──┐
     * Canal B ──┼──→ [Cola Central] ──→ Nodo procesa secuencialmente
     * Canal C ──┘
     * 
     * Cada canal tiene una hebra DEMONIO que lee y redirige.
     */
    record MensajeConOrigen(String mensaje, int canalOrigen) {}

    static Thread multiplexor(int idCanal,
                               BlockingQueue<String> canalEntrada,
                               BlockingQueue<MensajeConOrigen> colaUnificada) {
        Thread t = new Thread(() -> {
            while (true) {
                try {
                    String msg = canalEntrada.take(); // Bloqueante
                    colaUnificada.put(new MensajeConOrigen(msg, idCanal));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        });
        t.setDaemon(true); // ← DEMONIO: se muere cuando acaba el programa
        t.setName("Multiplexor-" + idCanal);
        t.start();
        return t;
    }

    static void demostrarMultiplexora() throws InterruptedException {
        System.out.println("\n═══ MULTIPLEXORA ═══");

        // Cola central unificada
        BlockingQueue<MensajeConOrigen> colaUnificada = new ArrayBlockingQueue<>(10);

        // 3 canales de entrada
        BlockingQueue<String> canal0 = new ArrayBlockingQueue<>(1);
        BlockingQueue<String> canal1 = new ArrayBlockingQueue<>(1);
        BlockingQueue<String> canal2 = new ArrayBlockingQueue<>(1);

        // Crear multiplexores (hebras demonio)
        multiplexor(0, canal0, colaUnificada);
        multiplexor(1, canal1, colaUnificada);
        multiplexor(2, canal2, colaUnificada);

        // Enviar mensajes por diferentes canales
        canal0.put("Mensaje A");
        canal2.put("Mensaje C");
        canal1.put("Mensaje B");

        // Recibir en la cola unificada
        for (int i = 0; i < 3; i++) {
            MensajeConOrigen msg = colaUnificada.take();
            System.out.println("Recibido: '" + msg.mensaje() + "' del canal " + msg.canalOrigen());
        }
    }

    /*
     * ╔════════════════════════════════════════════════════════════════════════╗
     * ║ RESUMEN: EJECUTORES Y CONCURRENCIA AVANZADA                          ║
     * ╠════════════════════════════════════════════════════════════════════════╣
     * ║                                                                       ║
     * ║ ExecutorService executor = Executors.newFixedThreadPool(N);            ║
     * ║                                                                       ║
     * ║ executor.execute(Runnable)     → Sin resultado                        ║
     * ║ Future<T> f = executor.submit(Callable<T>) → Con resultado            ║
     * ║ T resultado = f.get()          → Bloquea hasta obtener resultado      ║
     * ║ executor.shutdown()            → Cerrar pool (OBLIGATORIO)            ║
     * ║                                                                       ║
     * ║ BlockingQueue<T>:                                                     ║
     * ║   .put(e)  → Inserta, bloquea si llena                               ║
     * ║   .take()  → Extrae, bloquea si vacía                                ║
     * ║   new ArrayBlockingQueue<>(capacidad)                                 ║
     * ║                                                                       ║
     * ║ Hebra demonio:                                                        ║
     * ║   t.setDaemon(true);  → Antes de start()                             ║
     * ║   Se muere automáticamente con el programa                            ║
     * ╚════════════════════════════════════════════════════════════════════════╝
     */

    // ═══════════════════════════════════════════════════════════════════════
    // MAIN
    // ═══════════════════════════════════════════════════════════════════════

    public static void main(String[] args) throws Exception {
        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║  TEMA 5: EJECUTORES, CALLABLE, FUTURE, QUEUES       ║");
        System.out.println("╚══════════════════════════════════════════════════════╝\n");

        demostrarExecutorCallableFuture();
        demostrarExecutorConRunnable();
        Thread.sleep(1000);
        demostrarBlockingQueue();
        demostrarMultiplexora();
    }
}
