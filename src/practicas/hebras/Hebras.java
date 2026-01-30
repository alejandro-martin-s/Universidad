package practicas.hebras;

/**
 * Clase de utilidades para manejo de hebras (hilos).
 * Proporciona métodos estáticos para logging y creación de hilos.
 */
public class Hebras {
    
    /**
     * Imprime un mensaje de log con el nombre del hilo actual.
     * @param mensaje El mensaje a imprimir
     */
    public static void log(String mensaje) {
        System.out.println("[" + Thread.currentThread().getName() + "] " + mensaje);
    }
    
    /**
     * Crea y arranca un nuevo hilo con el Runnable proporcionado.
     * @param runnable La tarea a ejecutar en el nuevo hilo
     * @return El hilo creado
     */
    public static Thread thread(Runnable runnable) {
        Thread t = new Thread(runnable);
        t.start();
        return t;
    }
    
    /**
     * Crea y arranca un nuevo hilo daemon con el Runnable proporcionado.
     * @param runnable La tarea a ejecutar en el nuevo hilo
     * @return El hilo daemon creado
     */
    public static Thread daemonThread(Runnable runnable) {
        Thread t = new Thread(runnable);
        t.setDaemon(true);
        t.start();
        return t;
    }
    
    /**
     * Pausa el hilo actual por el tiempo especificado.
     * @param ms Milisegundos a pausar
     */
    public static void sleep(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
