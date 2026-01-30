package ejercicios.bloque_1.solucionesProfesora.prCuadrante;

public class Laberinto extends Cuadrante{

    private Posicion entrada,salida;

    public Laberinto(char[][] cuadrante,Posicion entrada,Posicion salida){
        super(cuadrante,' ','*');
        this.entrada = entrada;
        this.salida = salida;
    }

    @Override
    public boolean esSolucion(Camino camino) {
        Posicion pentrada = camino.posicion(0);
        return super.esSolucion(camino) && camino.posicion(0).equals(entrada) && camino.posicion(camino.longitud()-1).equals(salida);
    }

}
