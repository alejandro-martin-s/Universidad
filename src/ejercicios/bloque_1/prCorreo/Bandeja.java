package ejercicios.bloque_1.prCorreo;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase que gestiona la bandeja de entrada de mensajes de un contacto.
 * @author Primera Práctica
 * @version 1.0
 */
public class Bandeja {
    private Contacto propietario;
    private List<Mensaje> mensajes;

    /**
     * Constructor de la bandeja
     * @param propietario el contacto al que pertenece esta bandeja
     */
    public Bandeja(Contacto propietario) {
        if (propietario == null) {
            throw new IllegalArgumentException("El propietario no puede ser null");
        }
        this.propietario = propietario;
        this.mensajes = new ArrayList<>();
    }

    /**
     * Añade un mensaje a la bandeja
     * @param mensaje el mensaje a añadir
     */
    public void recibirMensaje(Mensaje mensaje) {
        if (mensaje == null) {
            throw new IllegalArgumentException("El mensaje no puede ser null");
        }
        if (!mensaje.getReceptor().equals(propietario)) {
            throw new IllegalArgumentException("El mensaje no está dirigido a este propietario");
        }
        mensajes.add(mensaje);
    }

    /**
     * Devuelve el número de mensajes en la bandeja
     * @return cantidad de mensajes
     */
    public int cantidadMensajes() {
        return mensajes.size();
    }

    /**
     * Obtiene un mensaje por su índice
     * @param indice índice del mensaje (0-based)
     * @return el mensaje en la posición especificada
     */
    public Mensaje getMensaje(int indice) {
        if (indice < 0 || indice >= mensajes.size()) {
            throw new IndexOutOfBoundsException("Índice fuera de rango");
        }
        return mensajes.get(indice);
    }

    /**
     * Elimina un mensaje de la bandeja
     * @param mensaje el mensaje a eliminar
     * @return true si el mensaje fue eliminado, false si no se encontró
     */
    public boolean eliminarMensaje(Mensaje mensaje) {
        return mensajes.remove(mensaje);
    }

    /**
     * Elimina un mensaje por su índice
     * @param indice índice del mensaje a eliminar
     * @return el mensaje eliminado
     */
    public Mensaje eliminarMensaje(int indice) {
        if (indice < 0 || indice >= mensajes.size()) {
            throw new IndexOutOfBoundsException("Índice fuera de rango");
        }
        return mensajes.remove(indice);
    }

    /**
     * Crea un mensaje de respuesta a partir de un mensaje recibido
     * @param mensajeOriginal el mensaje al que se responde
     * @param fecha fecha de la respuesta
     * @param asunto asunto de la respuesta
     * @param cuerpo cuerpo de la respuesta
     * @return nuevo mensaje de respuesta
     */
    public Mensaje responder(Mensaje mensajeOriginal, String fecha, String asunto, String cuerpo) {
        if (mensajeOriginal == null) {
            throw new IllegalArgumentException("El mensaje original no puede ser null");
        }
        if (!mensajes.contains(mensajeOriginal)) {
            throw new IllegalArgumentException("El mensaje no está en esta bandeja");
        }
        
        Contacto destinatario = mensajeOriginal.replyTo();
        String asuntoRespuesta = asunto != null ? asunto : "Re: " + mensajeOriginal.getAsunto();
        
    Mensaje respuesta = new Mensaje(propietario, destinatario, fecha, asuntoRespuesta, cuerpo);
    respuesta.enviar();
    return respuesta;
    }

    /**
     * Sobrecarga: crea un mensaje de respuesta usando asunto por defecto "Re: <asunto>"
     * @param mensajeOriginal el mensaje al que se responde
     * @param fecha fecha de la respuesta
     * @param cuerpo cuerpo de la respuesta
     * @return nuevo mensaje de respuesta
     */
    public Mensaje responder(Mensaje mensajeOriginal, String fecha, String cuerpo) {
        return responder(mensajeOriginal, fecha, null, cuerpo);
    }

    // Alias solicitados por algunos clientes
    public Mensaje mensaje(int indice) { return getMensaje(indice); }
    public boolean borrarMensaje(Mensaje mensaje) { return eliminarMensaje(mensaje); }

    /**
     * Devuelve todos los mensajes
     * @return lista de mensajes
     */
    public List<Mensaje> getMensajes() {
        return new ArrayList<>(mensajes); // Devolvemos una copia para proteger la encapsulación
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Bandeja de ").append(propietario.getNombre()).append(" ===\n");
        sb.append("Mensajes: ").append(mensajes.size()).append("\n\n");
        
        for (int i = 0; i < mensajes.size(); i++) {
            sb.append("--- Mensaje ").append(i + 1).append(" ---\n");
            sb.append(mensajes.get(i).toString()).append("\n\n");
        }
        
        return sb.toString();
    }
}