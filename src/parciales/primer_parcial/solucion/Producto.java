package parciales.primer_parcial.solucion;

import java.util.Objects;

public class Producto {
    private final String nombre;
    private final double precio;
    private final String referencia;

    public Producto(String nombre, String referencia, double precio){
        this.nombre = nombre;
        this.referencia = referencia;
        this.precio = precio;
    }

    public String nombre() {
        return nombre;
    }

    public double precio() {
        return precio;
    }

    public String referencia() {
        return referencia;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Producto producto = (Producto) o;
        return Objects.equals(referencia, producto.referencia);
    }

    @Override
    public int hashCode() {
        return Objects.hash(referencia);
    }

    @Override
    public String toString() {
        return nombre + " (" + referencia + ") - " + String.format("%.2f", precio()) + "€";
    }
}
