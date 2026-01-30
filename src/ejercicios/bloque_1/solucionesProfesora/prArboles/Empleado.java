package ejercicios.bloque_1.solucionesProfesora.prArboles;

import java.util.Objects;

public class Empleado {
    private final String nombre;
    private final String puesto;
    private final int sueldo;

    public Empleado(String nombre,String puesto,int sueldo){
        this.nombre = nombre;
        this.puesto = puesto;
        this.sueldo = sueldo;
    }

    public int sueldo() {
        return sueldo;
    }

    public String nombre() {
        return nombre;
    }

    public String puesto() {
        return puesto;
    }

    @Override
    public String toString() {
        return  nombre + " (" + puesto + ", " + sueldo + " €)";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Empleado empleado = (Empleado) o;
        return Objects.equals(nombre, empleado.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre);
    }
}
