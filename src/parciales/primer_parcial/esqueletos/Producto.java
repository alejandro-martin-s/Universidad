package parciales.primer_parcial.esqueletos;

import java.util.Objects;

public class Producto{
    private final String nombre;
    private final double precio;
    private final String referencia;

    public Producto(String nombre,String referencia, double precio){
        this.nombre = nombre;
        this.precio = precio;
        this.referencia = referencia;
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
       return false; //modificar
    }

    @Override
    public int hashCode() {
        return 0;//modificar
    }

    @Override
    public String toString() {

        return ""; //modificar
    }

}
