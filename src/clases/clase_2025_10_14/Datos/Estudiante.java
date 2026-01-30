package clases.clase_2025_10_14.Datos;

import java.util.List;
import java.util.Objects;

public class Estudiante {
    private final String nombre;
    private final int curso;
    private final int nota;
    private final List<String> actividades;



    public Estudiante(String nombre, int curso, int nota,List<String> actividades) {
        this.nombre = nombre;
        this.curso = curso;
        this.nota = nota;
        this.actividades = actividades;
    }

    public int nota() {

        return nota;
    }



    public String nombre() {
        return nombre;
    }



    public int curso() {
        return curso;
    }


    public  List<String> actividades() {
        return this.actividades;
    }



    public void imprimeActividades(){

        System.out.println("Lista de actividades: " + this.actividades);
    }

    @Override
    public String toString() {
        return "(" + nombre +
                ", curso =" + curso +
                ", nota =" + nota +
                ", actividades=" + actividades +
                ')';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Estudiante that = (Estudiante) o;
        return curso == that.curso && nota == that.nota && Objects.equals(nombre, that.nombre) && Objects.equals(actividades, that.actividades);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre, curso, nota, actividades);
    }
}