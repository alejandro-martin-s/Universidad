package proyectos.proyecto_02.prTIPSimulator;

/**
 * Interfaz para escuchar eventos del protocolo TIP.
 * Permite separar la lógica del protocolo de la interfaz gráfica.
 */
public interface TipListener {
    
    /**
     * Notificación de que se ha enviado un mensaje.
     * @param m El mensaje enviado
     * @param emisor El nodo que envía el mensaje
     */
    void mensajeEnviado(Mensaje m, int emisor);
    
    /**
     * Notificación de que se ha recibido un mensaje.
     * @param m El mensaje recibido
     * @param receptor El nodo que recibe el mensaje
     */
    void mensajeRecibido(Mensaje m, int receptor);
    
    /**
     * Notificación de cambio de estado de un nodo.
     * @param estado El nuevo estado
     * @param nodo El nodo que cambió de estado
     */
    void cambioEstado(Estado estado, int nodo);
}
