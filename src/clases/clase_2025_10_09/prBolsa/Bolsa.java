package clases.clase_2025_10_09.prBolsa;

import java.util.*;

public class Bolsa<T>  implements Iterable<T> {
    private Map<T,Integer> bolsa = new HashMap<>();
    private int numElem = 0;

    public int numElem() {
        return numElem;
    }
    public boolean vacia() {
        return numElem==0;
    }

    public boolean contiene(T o) {
        return bolsa.containsKey(o);
    }

    public int numVeces(T t){
        if (!bolsa.containsKey(t)) return 0;
        else return bolsa.get(t);
    }


    public boolean anyade(T t) {
        if (!bolsa.containsKey(t)) bolsa.put(t,1);
        else {
            int v = bolsa.get(t);
            bolsa.put(t,bolsa.get(t)+1);
        }
        numElem+=1;
        return true;
    }

    public boolean anyade(T t,int n){
        for (int i=0; i<n;i++)
            anyade(t);
        return true;
    }

    public boolean elimina(T t) {
        if (!bolsa.containsKey(t)) return false;
        if (bolsa.get(t)==1) bolsa.remove(t);
        else bolsa.put(t,bolsa.get(t)-1);
        numElem-=1;
        return true;
    }

    public boolean elimina(T t,int n){
        if (!bolsa.containsKey(t)) return false;
        if (bolsa.get(t)<=n) {
            numElem-=bolsa.get(t);
            bolsa.remove(t);

        } else {
            numElem-=n;
            bolsa.put(t,bolsa.get(t)-n);
        }
        return true;
    }


    public void vaciar() {
        bolsa.clear();
        numElem=0;
    }

    @Override
    public String toString() {
        return bolsa.toString();
    }


    @Override
    public Iterator<T> iterator() {
        return bolsa.keySet().iterator();
    }
}
