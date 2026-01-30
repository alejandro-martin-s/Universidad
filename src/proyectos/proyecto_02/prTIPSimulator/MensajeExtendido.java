package proyectos.proyecto_02.prTIPSimulator;

/**
 * Record extendido que incluye información adicional sobre el canal local.
 * Usado por las hebras multiplexoras para identificar de qué vecino viene el mensaje.
 * 
 * @param mensaje El mensaje original
 * @param idVecino El identificador local del canal/vecino del que viene el mensaje
 */
public record MensajeExtendido(Mensaje mensaje, int idVecino) {
    @Override
    public String toString() {
        return mensaje + " vía canal " + idVecino;
    }
}
