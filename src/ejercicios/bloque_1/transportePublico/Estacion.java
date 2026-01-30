package ejercicios.bloque_1.transportePublico;

import java.util.Objects;

public final class Estacion {
    private final String codigo;
    private final String nombre;
    private final int zona;

    public Estacion(String codigo, String nombre, int zona) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.zona = zona;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getZona() {
        return zona;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Estacion estacion = (Estacion) o;
        return Objects.equals(codigo, estacion.codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }

    @Override
    public String toString() {
        return codigo + " " + nombre + " (zona " + zona + ")";
    }
}
