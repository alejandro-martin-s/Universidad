package practicas.practica_01.prCuadrante;

/**
 * Laberinto: sólo valores ' ' (visitable) y '*' (muro). Debe ir de entrada a salida.
 */
public class Laberinto extends Cuadrante {
    private final Posicion entrada;
    private final Posicion salida;

    public Laberinto(char[][] cuad, Posicion entrada, Posicion salida) {
        super(cuad, ' ', '*');
        if (entrada == null || salida == null) {
            throw new IllegalArgumentException("Entrada y salida no pueden ser null");
        }
        this.entrada = entrada;
        this.salida = salida;
    }

    @Override
    public boolean esSolucion(Camino camino) {
        if (!super.esSolucion(camino)) return false;
        // Debe empezar en entrada y terminar en salida
        if (!entrada.equals(camino.posicion(0))) return false;
        if (!salida.equals(camino.posicion(camino.longitud() - 1))) return false;
        return true;
    }
}