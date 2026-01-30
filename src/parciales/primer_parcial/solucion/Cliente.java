package parciales.primer_parcial.solucion;

import java.util.Objects;

public class Cliente {
    private String nombre;
    private String dni;
    private boolean esVip;

    public Cliente(String nombre, String dni){
        this(nombre, dni, false);
    }

    public Cliente(String nombre, String dni, boolean esVip){
        this.nombre = nombre;
        this.dni = dni;
        this.esVip = esVip;
    }

    public String nombre() {
        return nombre;
    }

    public String dni() {
        return dni;
    }

    public boolean esVip(){
        return esVip;
    }

    /**
     * equals teniendo el cuenta el dni
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Cliente cliente = (Cliente) o;
        return Objects.equals(dni, cliente.dni);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dni);
    }

    @Override
    public String toString() {
        return nombre + " (" + dni + ")" + (esVip ? " [VIP]" : "");
    }
}
