package practicas.practica_03.agentes;

import java.util.Objects;

public class Posicion implements Comparable<Posicion> {
    private final int fila;
    private final int columna;

    public Posicion(int fila, int columna){
        this.fila = fila;
        this.columna = columna;
    }

    public int fila() { return fila; }
    public int columna() { return columna; }

    @Override
    public String toString() {
        return "(" + fila + "," + columna + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Posicion posicion = (Posicion) o;
        return fila == posicion.fila && columna == posicion.columna;
    }

    @Override
    public int hashCode() {
        return Objects.hash(fila, columna);
    }

    @Override
    public int compareTo(Posicion o) {
        int cmp = Integer.compare(this.fila, o.fila);
        if (cmp == 0) {
            return Integer.compare(this.columna, o.columna);
        }
        return cmp;
    }
}
