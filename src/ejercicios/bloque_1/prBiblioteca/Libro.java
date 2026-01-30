package ejercicios.bloque_1.prBiblioteca;

import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

public class Libro implements Publicacion, Comparable<Libro> {
    private final String titulo;
    private final Set<String> autores;
    private final int año;
    
    public Libro(String titulo,int año,String...autores){
        this.titulo = titulo;
        this.año = año;
        this.autores = new TreeSet<>();
        for (String autor : autores) {
            this.autores.add(autor);
        }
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
    public String toString() {
        return "Libro{" +
                "titulo='" + titulo + '\'' +
                ", autores=" + autores +
                ", año=" + año +
                '}';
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
    public int compareTo(Libro otro) {
        int comparacionTitulo = this.titulo.compareTo(otro.titulo);
        if (comparacionTitulo != 0) {
            return comparacionTitulo;
        }
        return Integer.compare(this.año, otro.año);
    }
}
