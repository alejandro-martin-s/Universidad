package ejercicios.bloque_1.solucionesProfesora.prCuadrante;

import java.util.Arrays;

public class Cuadrante {

    private char[][] cuadrante;
    private char visitable;
    private char[] novisitable;
    public Cuadrante(char[][] cuadrante,char visitable,char ... novisitable){
        this.cuadrante = cuadrante;
        String novis = String.valueOf(novisitable);

        boolean correcto=true;
        int i=0;
        int j;
        while (correcto && i< cuadrante.length){

            j=0;
            while (correcto && j<cuadrante.length){
                char elemento = cuadrante[i][j];
                int cor =  novis.indexOf(cuadrante[i][j]);
                if (cuadrante[i][j]==visitable || novis.indexOf(cuadrante[i][j])!=-1)
                    j++;
                else
                    correcto = false;
            }
            i++;
        }
        if (!correcto) throw new IllegalArgumentException("Argumentos incorrectos");
        this.visitable = visitable;
        this.novisitable = novisitable;
    }

    public int dimension(){
        return cuadrante.length;
    }
    private boolean posicionCorrecta(Posicion pos){
        return (pos.x()>=0 && pos.x()<dimension()&& pos.y()>=0 && pos.y()< dimension());
    }
    public char posicion(Posicion pos){
        if (!posicionCorrecta(pos)) throw new IllegalArgumentException("Posición "+pos+" no está en el cuadrante");
        return cuadrante[pos.x()][pos.y()];
    }

    public boolean esSolucion(Camino camino){
        for (int i = 0; i< camino.longitud(); i++){
            if (!posicionCorrecta(camino.posicion(i))||cuadrante[camino.posicion(i).x()][camino.posicion(i).y()]!=visitable)
                return false;
        }
        return true;
    }
}
