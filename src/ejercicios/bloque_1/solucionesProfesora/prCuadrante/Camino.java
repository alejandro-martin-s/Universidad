package ejercicios.bloque_1.solucionesProfesora.prCuadrante;

import java.util.Arrays;

public class Camino {
    private Posicion[] camino;

    public Camino(Posicion[] camino) {
        if (camino.length == 0) new IllegalArgumentException("Camino vacío");
        this.camino = camino;
        if (!esCamino(0)) new IllegalArgumentException("No es un camino");
    }

    private boolean esCamino(int i) {

        if (i == camino.length - 1) return true;
        else if (!camino[i].consecutiva(camino[i + 1])) return false;
        else return esCamino(i + 1);
    }

    private boolean auxiliarHorizontal(Posicion pos, Posicion[] camino, int i) {
        if (i == camino.length) return true;
        else if (pos.x() == camino[i].x() && Math.abs(pos.y() - camino[i].y()) == 1) return auxiliarHorizontal(camino[i],camino,i+1);
        else return false;
    }

    public boolean esHorizontal() {
        //si todos las posiciones son del tipo (a,b), (a,b+1), --
        return auxiliarHorizontal(camino[0], camino, 1);
    }

    private boolean auxiliarVertical(Posicion pos, Posicion[] camino, int i) {
        if (i == camino.length) return true;
        else if (pos.y() == camino[i].y() && Math.abs(pos.x() - camino[i].x()) == 1) return auxiliarVertical(camino[i],camino,i+1);
        else return false;
    }

    public boolean esVertical() {
        //si todos las posiciones son del tipo (a,b), (a,b+1), --
        return auxiliarVertical(camino[0], camino, 1);
    }

    public Posicion posicion(int i) {
        if (i >= camino.length || i <= -1) {
            new IllegalArgumentException("No es una posición válida en el camino");
        }
        return camino[i];
    }

    public int longitud(){
        return camino.length;
    }

    public String toString(){
        /*String str = "";
        for (Posicion pos: camino){
            str += pos;
        }
        return str;

         */
        return Arrays.toString(camino);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Camino camino1 = (Camino) o;
        return Arrays.equals(camino, camino1.camino);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(camino);
    }
}
