package practicas.practica_01.prCuadrante;

/**
 * Región marítima: válidos '~' (mar) y '+' (barco), visitable '+' (posiciones del barco).
 * Es solución si el camino es horizontal o vertical y todas sus posiciones están dentro del barco.
 */
public class RegionMaritima extends Cuadrante {
    public RegionMaritima(char[][] cuad) {
        super(cuad, '+', '~', '+');
    }

    @Override
    public boolean esSolucion(Camino camino) {
        if (camino == null || camino.longitud() == 0) return false;
        // Debe ser horizontal o vertical
        if (!(camino.esHorizontal() || camino.esVertical())) return false;
        // Y además cumplir las condiciones base (dentro y visitable '+')
        return super.esSolucion(camino);
    }
}