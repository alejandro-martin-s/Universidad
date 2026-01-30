package clases.clase_2025_10_09.prCartas;

import java.util.Iterator;
import java.util.*;

public class Mazo implements Iterable<Carta>{
    private Random r = new Random();
    private List<Carta> mazo = new ArrayList<>();
    private int numCartas;
    public Mazo(){
        for (Palo p:Palo.values()){//Palo.values()=array con los valores de Palo
            for (int i=0; i<10; i++){
                mazo.add(new Carta(p,i));
            }
        }
        numCartas = 40;
    }

    public void barajar(){
        for (int i=0; i<100;i++){
            int c1 = r.nextInt(40);
            int c2 = r.nextInt(40);
            if (c1!=c2){
                Carta copia = mazo.get(c1);
                mazo.set(c1,mazo.get(c2));
                mazo.set(c2,copia);
            }
        }
    }

    @Override
    public String toString() {
        return  mazo.toString() ;
    }

    public Carta extraer(){
        if (numCartas==0) throw new CartaException("El mazo está vacío");
        numCartas--;
        return mazo.remove(r.nextInt(numCartas));
    }

    public Carta extraer(int posicion){
        if (numCartas==0) throw new CartaException("El mazo está vacío");
        int pos = posicion;
        if (posicion>=numCartas) pos = numCartas-1;
        if (posicion<0) pos = 0;
        numCartas--;
        return mazo.remove(pos);
    }
    public void incluir(Carta c){
        if (!mazo.contains(c)) mazo.add(c);
        numCartas++;
    }
    public Carta primera(){
        if (numCartas==0) throw new CartaException("El mazo está vacío");
        return mazo.get(0);
    }
    class Iterador implements Iterator<Carta>{
        private int visitadas = 0;
        @Override
        public boolean hasNext() {
            return visitadas<numCartas;
        }

        @Override
        public Carta next() {
            return mazo.get(visitadas++);
        }
    }
    @Override
    public Iterator<Carta> iterator() {
        return new Iterador();
    }
    public void ordenar(){
        Collections.sort(mazo);
    }
    public void ordenar(Comparator<Carta> c){
        Collections.sort(mazo,c);
    }
    public void ordenarAlReves(){
        Collections.sort(mazo,new CartaComparator());
    }
}
