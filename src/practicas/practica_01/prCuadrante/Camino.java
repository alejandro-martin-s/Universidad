package practicas.practica_01.prCuadrante;

import java.util.Arrays;

/**
 * Representa un camino como una secuencia consecutiva de Posicion.
 */
public class Camino {
    private final Posicion[] posiciones;

    public Camino(Posicion[] posiciones) {
        if (posiciones == null || posiciones.length == 0) {
            throw new IllegalArgumentException("El camino debe tener al menos una posición");
        }
        // Copia defensiva
        this.posiciones = Arrays.copyOf(posiciones, posiciones.length);

        // Validar consecutividad
        for (int i = 1; i < this.posiciones.length; i++) {
            Posicion prev = this.posiciones[i - 1];
            Posicion curr = this.posiciones[i];
            if (prev == null || curr == null || !prev.consecutiva(curr)) {
                throw new IllegalArgumentException("Las posiciones del camino no son consecutivas en índice " + i);
            }
        }
    }

    public boolean esHorizontal() {
        if (posiciones.length < 2) return true;
        int fila = posiciones[0].x();
        for (int i = 1; i < posiciones.length; i++) {
            if (posiciones[i].x() != fila) return false;
        }
        return true;
    }

    public boolean esVertical() {
        if (posiciones.length < 2) return true;
        int col = posiciones[0].y();
        for (int i = 1; i < posiciones.length; i++) {
            if (posiciones[i].y() != col) return false;
        }
        return true;
    }

    public Posicion posicion(int indice) {
        if (indice < 0 || indice >= posiciones.length) {
            throw new IndexOutOfBoundsException("Índice fuera de rango");
        }
        return posiciones[indice];
    }

    public int longitud() { return posiciones.length; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < posiciones.length; i++) {
            if (i > 0) sb.append(", ");
            sb.append(posiciones[i].toString());
        }
        sb.append("]");
        return sb.toString();
    }
}