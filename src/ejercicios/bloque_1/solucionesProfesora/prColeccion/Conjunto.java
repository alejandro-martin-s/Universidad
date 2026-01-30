package ejercicios.bloque_1.solucionesProfesora.prColeccion;

public class Conjunto<T> extends Bolsa<T> {
    @Override
    public void add(T elem) {
        if (count(elem)==0){
            super.add(elem);
        }
    }


    @Override
    public String toString() {
        String str = "[ ";
        for (int i=0;i<numElem;i++){
            str+= bolsa[i] +" ";
        }
        return str + "]";
    }
}
