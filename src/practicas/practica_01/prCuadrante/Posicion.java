package practicas.practica_01.prCuadrante;

import java.util.Objects;

/**
 * Representa una posición discreta (fila x, columna y) en el plano.
 */
public class Posicion {
    private final int x; // fila
    private final int y; // columna

    public Posicion(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int x() { return x; }
    public int y() { return y; }

    /**
     * Dos posiciones son consecutivas si difieren exactamente una unidad en fila o columna (vecindad 4).
     */
    public boolean consecutiva(Posicion otra) {
        if (otra == null) return false;
        int dx = Math.abs(this.x - otra.x);
        int dy = Math.abs(this.y - otra.y);
        return (dx + dy) == 1;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Posicion)) return false;
        Posicion posicion = (Posicion) o;
        return x == posicion.x && y == posicion.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return "(" + x + "," + y + ")";
    }
}