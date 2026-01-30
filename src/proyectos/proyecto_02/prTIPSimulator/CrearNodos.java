package proyectos.proyecto_02.prTIPSimulator;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Clase auxiliar para crear diferentes configuraciones de nodos.
 * Proporciona métodos para inicializar topologías de prueba.
 */
public class CrearNodos {
    
    private static ExecutorService ex = Executors.newCachedThreadPool();

    /**
     * Configuración 1: 2 nodos conectados directamente
     * n0 <------->n1
     */
    public static void configuracion1(Panel panel) {
        int N = 2;
        Nodo[] nodo = new Nodo[N];
        BlockingQueue<Mensaje> canal0To1 = new ArrayBlockingQueue<>(1);
        BlockingQueue<Mensaje> canal1To0 = new ArrayBlockingQueue<>(1);
        nodo[0] = new Nodo(0, canal1To0, canal0To1);
        nodo[1] = new Nodo(1, canal0To1, canal1To0);
        
        for (int i = 0; i < N; i++) {
            nodo[i].add(panel);
        }
        for (int i = 0; i < N; i++) {
            ex.execute(nodo[i]);
        }
    }

    /**
     * Configuración 2: 3 nodos en línea
     * n0 <------->n1<------->n2
     */
    public static void configuracion2(Panel panel) {
        int N = 3;
        Nodo[] nodo = new Nodo[N];
        BlockingQueue<Mensaje> canal0To1 = new ArrayBlockingQueue<>(1);
        BlockingQueue<Mensaje> canal1To0 = new ArrayBlockingQueue<>(1);
        BlockingQueue<Mensaje> canal1To2 = new ArrayBlockingQueue<>(1);
        BlockingQueue<Mensaje> canal2To1 = new ArrayBlockingQueue<>(1);

        nodo[0] = new Nodo(0, canal1To0, canal0To1);
        nodo[1] = new Nodo(1, canal0To1, canal1To0, canal2To1, canal1To2);
        nodo[2] = new Nodo(2, canal1To2, canal2To1);

        for (int i = 0; i < N; i++) {
            nodo[i].add(panel);
        }
        for (int i = 0; i < N; i++) {
            ex.execute(nodo[i]);
        }
    }

    /**
     * Configuración 3: 4 nodos en estrella con un brazo
     *  n0 <--> n1 <--> n2
     *          |
     *          v
     *          n3
     */
    public static void configuracion3(Panel panel) {
        int N = 4;
        Nodo[] nodo = new Nodo[N];
        BlockingQueue<Mensaje> canal0To1 = new ArrayBlockingQueue<>(1);
        BlockingQueue<Mensaje> canal1To0 = new ArrayBlockingQueue<>(1);
        BlockingQueue<Mensaje> canal1To2 = new ArrayBlockingQueue<>(1);
        BlockingQueue<Mensaje> canal2To1 = new ArrayBlockingQueue<>(1);
        BlockingQueue<Mensaje> canal1To3 = new ArrayBlockingQueue<>(1);
        BlockingQueue<Mensaje> canal3To1 = new ArrayBlockingQueue<>(1);
        
        nodo[0] = new Nodo(0, canal1To0, canal0To1);
        nodo[1] = new Nodo(1, canal0To1, canal1To0, canal2To1, canal1To2, canal3To1, canal1To3);
        nodo[2] = new Nodo(2, canal1To2, canal2To1);
        nodo[3] = new Nodo(3, canal1To3, canal3To1);

        for (int i = 0; i < N; i++) {
            nodo[i].add(panel);
        }
        for (int i = 0; i < N; i++) {
            ex.execute(nodo[i]);
        }
    }

    /**
     * Configuración 4: 5 nodos
     *  n0 <--> n1 <--> n2 <--> n4
     *          |
     *          v
     *          n3
     */
    public static void configuracion4(Panel panel) {
        int N = 5;
        Nodo[] nodo = new Nodo[N];
        BlockingQueue<Mensaje> canal0To1 = new ArrayBlockingQueue<>(1);
        BlockingQueue<Mensaje> canal1To0 = new ArrayBlockingQueue<>(1);
        BlockingQueue<Mensaje> canal1To2 = new ArrayBlockingQueue<>(1);
        BlockingQueue<Mensaje> canal2To1 = new ArrayBlockingQueue<>(1);
        BlockingQueue<Mensaje> canal1To3 = new ArrayBlockingQueue<>(1);
        BlockingQueue<Mensaje> canal3To1 = new ArrayBlockingQueue<>(1);
        BlockingQueue<Mensaje> canal4To2 = new ArrayBlockingQueue<>(1);
        BlockingQueue<Mensaje> canal2To4 = new ArrayBlockingQueue<>(1);
        
        nodo[0] = new Nodo(0, canal1To0, canal0To1);
        nodo[1] = new Nodo(1, canal0To1, canal1To0, canal2To1, canal1To2, canal3To1, canal1To3);
        nodo[2] = new Nodo(2, canal1To2, canal2To1, canal4To2, canal2To4);
        nodo[3] = new Nodo(3, canal1To3, canal3To1);
        nodo[4] = new Nodo(4, canal2To4, canal4To2);

        for (int i = 0; i < N; i++) {
            nodo[i].add(panel);
        }
        for (int i = 0; i < N; i++) {
            ex.execute(nodo[i]);
        }
    }

    /**
     * Configuración 5: 7 nodos
     *  n0 <--> n1 <--> n2 <--> n4
     *          |
     *          v
     *  n5 <--> n3 <--> n6
     */
    public static void configuracion5(Panel panel) {
        int N = 7;
        Nodo[] nodo = new Nodo[N];
        BlockingQueue<Mensaje> canal0To1 = new ArrayBlockingQueue<>(1);
        BlockingQueue<Mensaje> canal1To0 = new ArrayBlockingQueue<>(1);
        BlockingQueue<Mensaje> canal1To2 = new ArrayBlockingQueue<>(1);
        BlockingQueue<Mensaje> canal2To1 = new ArrayBlockingQueue<>(1);
        BlockingQueue<Mensaje> canal1To3 = new ArrayBlockingQueue<>(1);
        BlockingQueue<Mensaje> canal3To1 = new ArrayBlockingQueue<>(1);
        BlockingQueue<Mensaje> canal4To2 = new ArrayBlockingQueue<>(1);
        BlockingQueue<Mensaje> canal2To4 = new ArrayBlockingQueue<>(1);
        BlockingQueue<Mensaje> canal5To3 = new ArrayBlockingQueue<>(1);
        BlockingQueue<Mensaje> canal3To5 = new ArrayBlockingQueue<>(1);
        BlockingQueue<Mensaje> canal6To3 = new ArrayBlockingQueue<>(1);
        BlockingQueue<Mensaje> canal3To6 = new ArrayBlockingQueue<>(1);
        
        nodo[0] = new Nodo(0, canal1To0, canal0To1);
        nodo[1] = new Nodo(1, canal0To1, canal1To0, canal2To1, canal1To2, canal3To1, canal1To3);
        nodo[2] = new Nodo(2, canal1To2, canal2To1, canal4To2, canal2To4);
        nodo[3] = new Nodo(3, canal1To3, canal3To1, canal5To3, canal3To5, canal6To3, canal3To6);
        nodo[4] = new Nodo(4, canal2To4, canal4To2);
        nodo[5] = new Nodo(5, canal3To5, canal5To3);
        nodo[6] = new Nodo(6, canal3To6, canal6To3);

        for (int i = 0; i < N; i++) {
            nodo[i].add(panel);
        }
        for (int i = 0; i < N; i++) {
            ex.execute(nodo[i]);
        }
    }

    /**
     * Inicializa una configuración de 3 nodos en línea: 0 -- 1 -- 2
     * (Mantenido para compatibilidad)
     * 
     * @param panel Panel de la GUI
     * @param nodos Array donde se almacenarán los nodos creados
     * @param executor Ejecutor para arrancar los hilos
     */
    public static void inicializar(Panel panel, Nodo[] nodos, ExecutorService executor) {
        // Crear canales bidireccionales
        BlockingQueue<Mensaje> canal0To1 = new ArrayBlockingQueue<>(1);
        BlockingQueue<Mensaje> canal1To0 = new ArrayBlockingQueue<>(1);
        BlockingQueue<Mensaje> canal1To2 = new ArrayBlockingQueue<>(1);
        BlockingQueue<Mensaje> canal2To1 = new ArrayBlockingQueue<>(1);

        // Crear nodos
        // Nodo 0: conectado solo a nodo 1
        nodos[0] = new Nodo(0, canal1To0, canal0To1);
        
        // Nodo 1: conectado a nodos 0 y 2
        nodos[1] = new Nodo(1, canal0To1, canal1To0, canal2To1, canal1To2);
        
        // Nodo 2: conectado solo a nodo 1
        nodos[2] = new Nodo(2, canal1To2, canal2To1);

        // Añadir listeners
        for (Nodo nodo : nodos) {
            nodo.addListener(panel);
        }

        // Actualizar referencia en el panel
        panel.setNodos(nodos);

        // Arrancar nodos
        for (Nodo nodo : nodos) {
            executor.execute(nodo);
        }
    }

    /**
     * Configuración alternativa: 2 nodos conectados directamente: 0 -- 1
     */
    public static void inicializar2Nodos(Panel panel, Nodo[] nodos, ExecutorService executor) {
        BlockingQueue<Mensaje> canal0To1 = new ArrayBlockingQueue<>(1);
        BlockingQueue<Mensaje> canal1To0 = new ArrayBlockingQueue<>(1);

        nodos[0] = new Nodo(0, canal1To0, canal0To1);
        nodos[1] = new Nodo(1, canal0To1, canal1To0);

        for (Nodo nodo : nodos) {
            nodo.addListener(panel);
        }

        panel.setNodos(nodos);

        for (Nodo nodo : nodos) {
            executor.execute(nodo);
        }
    }

    /**
     * Configuración alternativa: 4 nodos en estrella
     *       0
     *       |
     *   2 - 1 - 3
     */
    public static void inicializar4NodosEstrella(Panel panel, Nodo[] nodos, ExecutorService executor) {
        BlockingQueue<Mensaje> canal0To1 = new ArrayBlockingQueue<>(1);
        BlockingQueue<Mensaje> canal1To0 = new ArrayBlockingQueue<>(1);
        BlockingQueue<Mensaje> canal1To2 = new ArrayBlockingQueue<>(1);
        BlockingQueue<Mensaje> canal2To1 = new ArrayBlockingQueue<>(1);
        BlockingQueue<Mensaje> canal1To3 = new ArrayBlockingQueue<>(1);
        BlockingQueue<Mensaje> canal3To1 = new ArrayBlockingQueue<>(1);

        // Nodo 0: conectado solo a nodo 1
        nodos[0] = new Nodo(0, canal1To0, canal0To1);
        
        // Nodo 1: conectado a nodos 0, 2 y 3 (centro de la estrella)
        nodos[1] = new Nodo(1, canal0To1, canal1To0, canal2To1, canal1To2, canal3To1, canal1To3);
        
        // Nodo 2: conectado solo a nodo 1
        nodos[2] = new Nodo(2, canal1To2, canal2To1);
        
        // Nodo 3: conectado solo a nodo 1
        nodos[3] = new Nodo(3, canal1To3, canal3To1);

        for (Nodo nodo : nodos) {
            nodo.addListener(panel);
        }

        panel.setNodos(nodos);

        for (Nodo nodo : nodos) {
            executor.execute(nodo);
        }
    }
}
