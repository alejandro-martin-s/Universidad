package ejercicios.bloque_1.prCorreo;

import java.util.Objects;

/**
 * Clase que representa un contacto con nombre completo y dirección de correo electrónico.
 */
public class Contacto {
    private String nombre;
    private String email;
    private final Bandeja bandeja;

    /**
     * Constructor del contacto
     * @param nombre nombre completo del contacto
     * @param email dirección de email del contacto
     * @throws IllegalArgumentException si el email no contiene '@'
     */
    public Contacto(String nombre, String email) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("El email debe contener el carácter '@'");
        }
        this.nombre = nombre;
        this.email = email;
        this.bandeja = new Bandeja(this);
    }

    // === GETTERS ===
    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }

    public Bandeja bandeja() {
        return bandeja;
    }

    // === SETTERS ===
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        this.nombre = nombre;
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("El email debe contener el carácter '@'");
        }
        this.email = email;
    }

    @Override
    public String toString() {
        return nombre + " <" + email + ">";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Contacto contacto = (Contacto) obj;
        return Objects.equals(email, contacto.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(email);
    }
}