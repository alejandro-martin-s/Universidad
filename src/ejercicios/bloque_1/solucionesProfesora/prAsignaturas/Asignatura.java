package ejercicios.bloque_1.solucionesProfesora.prAsignaturas;

import java.util.Objects;

public class Asignatura {
    private final String nombre;
    private final String codigo;
    private final int curso;
    public Asignatura(String codigo,String nombre,int curso){
        this.codigo = codigo;
        this.curso = curso;
        this.nombre = nombre;
    }

    public String nombre() {
        return nombre;
    }

    public int curso() {
        return curso;
    }

    public String codigo(){
        return codigo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Asignatura that = (Asignatura) o;

        return Objects.equals(codigo, that.codigo);
    }

    @Override
    public int hashCode() {

        return Objects.hash(codigo);
    }
    public String toString(){
        return codigo+" - "+nombre+" ("+curso+")";
    }

}
