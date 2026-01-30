package ejercicios.bloque_1.solucionesProfesora.prColeccion;


import java.util.Iterator;

public class Bolsa<T> implements Coleccion<T> {

    int numElem = 0;//número total de elementos en la
    int indice = -1;//índice por donde voy almacenando
    T[] bolsa = (T[]) new Object[10];
    int[] cont = new int[10];
    //cont[i] es el número de apariciones de bolsa[i] en la bolsa

    @Override
    public int size() {
        return numElem;
    }

    private int indice(T elem){
        //indice de elem en la bolsa, si está
        //-1 en otro caso
        for (int i=0;i<=indice;i++){
            if (elem.equals(bolsa[i])) return i;
        }
        return -1;
    }
    @Override
    public boolean contains(T elem) {

        return indice(elem)!=-1;
    }

    @Override
    public int count(T elem) {
        int ind = indice(elem);
        if (ind!=-1) return cont[ind];
        return 0;
    }

    @Override
    public void add(T elem) {
        int ind = indice(elem);
        if (ind!=-1){
            cont[ind]++;
        } else {
            if (indice+1==bolsa.length){
                T[] copia = (T[]) new Object[bolsa.length+10];
                System.arraycopy(bolsa,0,copia,0,bolsa.length);
                bolsa = copia;
            }
            indice++;
            bolsa[indice]=elem;
            cont[indice]=1;
        }
        numElem++;
    }

    @Override
    public void addAll(Coleccion<T> c) {

        for (T elem:(T[])c.toArray()){
            add(elem);
        }
    }

    @Override
    public void remove(T elem) {
        int ind = indice(elem);
        if (ind!=-1){
            cont[ind]--;
            if (cont[ind]==0){ //muevo todos los elementos a la izquierda
                for (int i=ind;i<indice;i++){
                    bolsa[i]=bolsa[i+1];
                    cont[i] = cont[i+1];
                }
                indice--;
            }
            numElem--;
        }
    }

    @Override
    public void removeAll(Coleccion<T> c) {
        for (Object elem:c.toArray()){
            remove((T)elem);
        }
    }

    @Override
    public void clear() {
        numElem=0;
        indice=-1;
    }

    @Override
    public T get() {
        if (numElem==0) throw new RuntimeException("La bolsa está vacía");
        T elem = bolsa[indice];
        cont[indice]--;
        if (cont[indice]==0)
            indice--;
        numElem--;
        return elem;
    }

    @Override
    public Object[] toArray() {
        T[] array = (T[]) new Object[numElem];
        int pos = 0;
        for (int i=0;i<=indice;i++){
            for (int j=0; j<cont[i];j++){
                array[pos]=bolsa[i];
                pos++;
            }
        }
        return array;
    }

    public String toString(){
        String str = "[ ";
        for (int i=0; i<=indice;i++){
            str += "("+bolsa[i]+","+cont[i]+") ";
        }
        return str + "]";
    }

    private class Iterador implements Iterator<T>{
        int visitados = 0;
        int indiceAuxiliar = 0;
        int[] copiaCont = new int[cont.length];
        public Iterador(){
            System.arraycopy(cont,0,copiaCont,0,cont.length);
        }
        @Override
        public boolean hasNext() {
            return visitados<numElem;
        }

        @Override
        public T next() {
            if (copiaCont[indiceAuxiliar]==0)
                indiceAuxiliar++;
            copiaCont[indiceAuxiliar]--;
            visitados++;
            return bolsa[indiceAuxiliar];
        }
    }
    @Override
    public Iterator<T> iterator() {
        return new Iterador();
    }
}
