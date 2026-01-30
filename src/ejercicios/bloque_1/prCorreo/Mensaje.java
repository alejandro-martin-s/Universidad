package ejercicios.bloque_1.prCorreo;

import java.util.Objects;

/**
 * Clase que representa un mensaje de correo electrónico.
 * @author Primera Práctica
 * @version 1.0
 */
public class Mensaje {
    protected Contacto emisor;
    protected Contacto receptor;
    protected String fecha;
    protected String asunto;
    protected String cuerpo;

    /**
     * Constructor del mensaje
     * @param emisor quien envía el mensaje
     * @param receptor quien recibe el mensaje
     * @param fecha fecha del mensaje
     * @param asunto asunto del mensaje
     * @param cuerpo contenido del mensaje
     */
    public Mensaje(Contacto emisor, Contacto receptor, String fecha, String asunto, String cuerpo) {
        if (emisor == null || receptor == null) {
            throw new IllegalArgumentException("Emisor y receptor no pueden ser null");
        }
        if (fecha == null || fecha.trim().isEmpty()) {
            throw new IllegalArgumentException("La fecha no puede estar vacía");
        }
        this.emisor = emisor;
        this.receptor = receptor;
        this.fecha = fecha;
        this.asunto = asunto != null ? asunto : "";
        this.cuerpo = cuerpo != null ? cuerpo : "";
    }

    // === GETTERS (solo lectura según especificaciones) ===
    public Contacto getEmisor() {
        return emisor;
    }

    public Contacto getReceptor() {
        return receptor;
    }

    public String getFecha() {
        return fecha;
    }

    public String getAsunto() {
        return asunto;
    }

    public String getCuerpo() {
        return cuerpo;
    }

    /**
     * Devuelve el contacto al que se debe responder (por defecto: emisor)
     * @return contacto de respuesta
     */
    public Contacto replyTo() {
        return emisor;
    }

    /**
     * Simula el envío del mensaje añadiéndolo a la bandeja del receptor
     */
    public void enviar() {
        receptor.bandeja().recibirMensaje(this);
        System.out.println("Mensaje enviado de " + emisor.getNombre() + " a " + receptor.getNombre());
    }

    @Override
    public String toString() {
        String primeraLinea = cuerpo.contains("\n") ? 
                             cuerpo.substring(0, cuerpo.indexOf("\n")) : cuerpo;
        if (primeraLinea.length() > 50) {
            primeraLinea = primeraLinea.substring(0, 47) + "...";
        }
        
        return String.format("De: %s\nPara: %s\nFecha: %s\nAsunto: %s\n%s",
                           emisor.toString(),
                           receptor.toString(),
                           fecha,
                           asunto,
                           primeraLinea);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Mensaje mensaje = (Mensaje) obj;
        return Objects.equals(emisor, mensaje.emisor) && 
               Objects.equals(fecha, mensaje.fecha);
    }

    @Override
    public int hashCode() {
        return Objects.hash(emisor, fecha);
    }
}