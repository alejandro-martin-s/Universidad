package clases.clase_2025_10_02;

import java.util.Arrays;

public class BolsaEnt implements ColeccionEnt{

    int[] bolsa;
    int numElem = 0;
    public BolsaEnt(int N){
        //N-1 es el elemento mayor que puede haber en una bolsa
        bolsa = new int[N];
    }
    @Override
    public int size() {
        return numElem;
    }

    private boolean enRango(int elem){
        return elem>=0 && elem<bolsa.length;
    }
    @Override
    public boolean contains(int elem) {
        return enRango(elem)?bolsa[elem]>0:false;
    }

    @Override
    public int count(int elem) {
        return contains(elem)?bolsa[elem]:0;
    }

    @Override
    public void add(int elem) {
        if (enRango(elem)){
            bolsa[elem]++;
            numElem++;
        }
    }

    @Override
    public void addAll(ColeccionEnt c) {
        for (int elem=0;elem<bolsa.length;elem++){
            for (int j=0;j<c.count(elem);j++){
                add(elem);
            }
        }
    }

    @Override
    public void remove(int elem) {
        if (count(elem)>0){
            bolsa[elem]--;
            numElem--;
        }
    }

    @Override
    public void removeAll(ColeccionEnt c) {
        for (int elem=0;elem<bolsa.length;elem++){
            if (count(elem)<c.count(elem)){
                numElem-=count(elem);
            } else {
                numElem-=c.count(elem);
            }
            for (int j=0;j<c.count(elem);j++){
                remove(elem);
            }

        }
    }

    @Override
    public void clear() {
        for (int i=0;i<bolsa.length;i++){
            bolsa[i]=0;
        }
        numElem=0;
    }

    @Override
    public int get() {
        if (numElem==0) throw new RuntimeException("La bolsa está vacía");
        else {
            int i=0;
            while (bolsa[i]==0){
                i++;
            }
            bolsa[i]--;
            numElem--;
            return i;
        }
    }

    public String toString(){
        String str = "[ ";
        for (int i=0;i<bolsa.length;i++){
            if (bolsa[i]>0){
                str+="("+i+","+bolsa[i]+") ";
            }
        }
        return str +" ]";
    }

    public boolean equals(Object o){
        if (o==this) return true;
        else if (o==null||o.getClass()!=this.getClass()) return false;
        else {
            BolsaEnt b = (BolsaEnt) o;
            return Arrays.equals(bolsa,b.bolsa);
        }
    }
}
