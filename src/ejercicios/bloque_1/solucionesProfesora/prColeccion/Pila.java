package ejercicios.bloque_1.solucionesProfesora.prColeccion;


import java.util.Arrays;
import java.util.Iterator;

public class Pila<T> implements Coleccion<T> {
    private int cima = -1;
    private T[] pila = (T[]) new Object[10];

    public Pila(){
        super();
    }

    public Pila(T[] c){
        for (T elem: c){
            add(elem);
        }
    }
    @Override
    public int size() {
        return cima+1;
    }

    @Override
    public boolean contains(T elem) {
        for (int i=0;i<=cima;i++)
            if (elem.equals(pila[i])) return true;
        return false;
    }

    @Override
    public int count(T elem) {
        int cont = 0;
        for (int i=0;i<=cima;i++)
            if (elem.equals(pila[i])) cont++;
        return cont;
    }

    @Override
    public void add(T elem) {
        if (cima+1==pila.length){
            T[] aux = (T[]) new Object[pila.length+10];
            System.arraycopy(pila,0,aux,0,pila.length);
            pila = aux;
        }
        cima++;
        pila[cima]=elem;
    }

    @Override
    public void addAll(Coleccion<T> c) {
        T[] array = (T[]) c.toArray();
        for (T elem:array){
            add(elem);
        }
    }

    @Override
    public void remove(T elem) {

    }

    @Override
    public void removeAll(Coleccion<T> c) {

    }

    @Override
    public void clear() {
        cima = -1;
    }

    @Override
    public T get() {
        if (cima==-1) throw new IllegalArgumentException("Pila Vacía");
        else {
            cima--;
            return pila[cima+1];
        }
    }

    @Override
    public Object[] toArray() {
        T[] array = (T[]) new Object[cima+1];
        System.arraycopy(pila,0,array,0,cima+1);
        return array;
    }

    public String toString(){
        T[] copia = (T[]) new Object[cima+1];
        System.arraycopy(pila,0,copia,0,cima+1);
        return Arrays.toString(copia);

    }


    @Override
    public Iterator<T> iterator() {
        return new Iterador();
    }

    private class Iterador implements Iterator<T>{

        int indice = cima;

        @Override
        public boolean hasNext() {
            return  indice>-1;
        }

        @Override
        public T next() {
            return pila[indice--];
        }

    }
}
