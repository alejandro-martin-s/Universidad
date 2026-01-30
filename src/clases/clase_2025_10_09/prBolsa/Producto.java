package clases.clase_2025_10_09.prBolsa;

import java.util.Objects;

public class Producto {
    private final String nombre;
    private double precio;

    public Producto(String nombre,double precio){
        this.nombre = nombre;
        this.precio = precio;
    }

    public double getPrecio() {
        return precio;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Producto producto = (Producto) o;
        return producto.precio== precio  && nombre.equals(producto.nombre);
    }

    @Override
    public int hashCode() {
        return 37*nombre.hashCode()+13*Objects.hashCode(precio);
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return
                "(nombre='" + nombre + '\'' +
                ", precio=" + precio +")";
    }

}
