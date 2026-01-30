package practicas.practica_01.prCuadrante;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * Representa un cuadrante cuadrado de caracteres.
 */
public class Cuadrante {
    protected final char[][] cuad;
    protected final int n; // dimensión n x n
    protected final char visitable;
    protected final Set<Character> validos;

    public Cuadrante(char[][] cuad, char visitable, char... validos) {
        if (cuad == null || cuad.length == 0 || cuad.length != cuad[0].length) {
            throw new IllegalArgumentException("El cuadrante debe ser cuadrado y no vacío");
        }
        this.n = cuad.length;
        // Copia defensiva superficial (filas)
        this.cuad = new char[n][n];
        for (int i = 0; i < n; i++) {
            if (cuad[i] == null || cuad[i].length != n) {
                throw new IllegalArgumentException("Todas las filas deben tener longitud " + n);
            }
            System.arraycopy(cuad[i], 0, this.cuad[i], 0, n);
        }
        this.visitable = visitable;
        this.validos = new HashSet<>();
        // Cargar válidos
        for (char c : validos) this.validos.add(c);
        // Si no se proporcionó el visitable entre válidos, lo aceptamos igualmente como válido
        this.validos.add(visitable);
        // Validar contenido
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (!this.validos.contains(this.cuad[i][j])) {
                    throw new IllegalArgumentException("Valor no válido en cuadrante: '" + this.cuad[i][j] + "'");
                }
            }
        }
    }

    public int dimension() { return n; }

    public char posicion(Posicion p) {
        Objects.requireNonNull(p, "Posición no puede ser null");
        if (p.x() < 0 || p.x() >= n || p.y() < 0 || p.y() >= n) {
            throw new IllegalArgumentException("Posición fuera de los límites del cuadrante");
        }
        return cuad[p.x()][p.y()];
    }

    /**
     * Una solución base: todas las posiciones del camino deben estar dentro del cuadrante y ser visitables.
     * Subclases pueden añadir restricciones extra.
     */
    public boolean esSolucion(Camino camino) {
        if (camino == null || camino.longitud() == 0) return false;
        for (int i = 0; i < camino.longitud(); i++) {
            Posicion p = camino.posicion(i);
            if (p.x() < 0 || p.x() >= n || p.y() < 0 || p.y() >= n) return false;
            if (cuad[p.x()][p.y()] != visitable) return false;
        }
        return true;
    }
}