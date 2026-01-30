package proyectos.proyecto_02.prTIPSimulator;

/**
 * Record inmutable que representa un mensaje en el protocolo TIP.
 * 
 * @param tipo El tipo de mensaje (req, ack, cara, cruz, etc.)
 * @param emisor El identificador del nodo que envía el mensaje
 */
public record Mensaje(TipoMensaje tipo, int emisor) {
    @Override
    public String toString() {
        return "[" + tipo + " de nodo " + emisor + "]";
    }
}
