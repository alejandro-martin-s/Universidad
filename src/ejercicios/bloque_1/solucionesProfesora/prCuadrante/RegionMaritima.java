package ejercicios.bloque_1.solucionesProfesora.prCuadrante;

public class RegionMaritima extends Cuadrante{

    public RegionMaritima(char[][] cuadrante){
        super(cuadrante,'+','~');
    }

    public boolean esSolucion(Camino camino){
        return super.esSolucion(camino) && (camino.esHorizontal() || camino.esVertical());
    }
}
