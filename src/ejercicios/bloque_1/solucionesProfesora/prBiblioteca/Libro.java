package ejercicios.bloque_1.solucionesProfesora.prBiblioteca;

import java.util.*;
public class Libro implements Publicacion,Comparable<Libro>{
    private final String titulo;
    private final Set<String> autores = new HashSet<>();
    private final int año;
    public Libro(String titulo,int año,String...autores){
        this.titulo = titulo;
        this.año = año;
        for (String autor:autores)
            this.autores.add(autor);
    }
    @Override
    public String titulo() {
        return titulo;
    }

    @Override
    public Set<String> autores() {
        return autores;
    }

    @Override
    public int año() {
        return año;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Libro libro = (Libro) o;
        return año == libro.año && Objects.equals(titulo, libro.titulo) && Objects.equals(autores, libro.autores);
    }

    @Override
    public int hashCode() {
        return Objects.hash(titulo, autores, año);
    }

    @Override
    public String toString() {
        return "Libro{" +
                "titulo='" + titulo + '\'' +
                ", autores=" + autores +
                ", año=" + año +
                '}';
    }

    @Override
    public int compareTo(Libro o) {
        if (equals(o)) return 0;
        else if (titulo.compareTo(o.titulo)==0) return año-o.año;
        else return titulo.compareTo(o.titulo);
    }
}
