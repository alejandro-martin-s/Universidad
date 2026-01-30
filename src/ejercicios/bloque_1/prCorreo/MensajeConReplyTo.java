package ejercicios.bloque_1.prCorreo;

/**
 * Extiende Mensaje para permitir un contacto de respuesta distinto al emisor.
 */
public class MensajeConReplyTo extends Mensaje {
    private Contacto contactoRespuesta;

    /**
     * Constructor equivalente a Mensaje (respuesta = emisor)
     */
    public MensajeConReplyTo(Contacto emisor, Contacto receptor, String fecha,
                             String asunto, String cuerpo) {
        super(emisor, receptor, fecha, asunto, cuerpo);
        this.contactoRespuesta = emisor;
    }

    /**
     * Constructor con contacto de respuesta específico.
     */
    public MensajeConReplyTo(Contacto emisor, Contacto receptor, String fecha,
                             String asunto, String cuerpo, Contacto contactoRespuesta) {
        super(emisor, receptor, fecha, asunto, cuerpo);
        this.contactoRespuesta = (contactoRespuesta != null) ? contactoRespuesta : emisor;
    }

    @Override
    public Contacto replyTo() {
        return contactoRespuesta;
    }

    public Contacto getContactoRespuesta() {
        return contactoRespuesta;
    }

    public void setContactoRespuesta(Contacto contactoRespuesta) {
        this.contactoRespuesta = (contactoRespuesta != null) ? contactoRespuesta : emisor;
    }

    @Override
    public String toString() {
        String base = super.toString();
        if (!contactoRespuesta.equals(emisor)) {
            base += "\nResponder a: " + contactoRespuesta.toString();
        }
        return base;
    }
}