package clases.clase_2025_10_02;

public class PilaEnt implements ColeccionEnt{
    int[] pila = new int[10];
    int cima = -1;
    @Override
    public int size() {
        return cima+1;
    }

    @Override
    public boolean contains(int elem) {
        for (int i=0; i<=cima; i++){
            if (pila[i] == elem) return true;
        }
        return false;
    }

    @Override
    public int count(int elem) {
        int contador = 0;
        for (int i=0; i<=cima; i++){
            if (pila[i] == elem) contador++;
        }
        return contador;
    }

    @Override
    public void add(int elem) {
        if (cima<pila.length-1){
            cima++;
            pila[cima]=elem;
        }
    }

    @Override
    public void addAll(ColeccionEnt c) {
        ColeccionEnt temp = new PilaEnt();
        int size = c.size();
        for (int i=0; i<size; i++){
            int elem = c.get();
            temp.add(elem);
        }
        for (int i=0; i<size; i++){
            int elem = temp.get();
            this.add(elem);
        }
    }

    @Override
    public void remove(int elem) {
        PilaEnt temp = new PilaEnt();
        boolean eliminado = false;
        while (cima >= 0){
            int actual = this.get();
            if (!eliminado && actual == elem){
                eliminado = true;
            } else {
                temp.add(actual);
            }
        }
        while (temp.size() > 0){
            this.add(temp.get());
        }
    }

    @Override
    public void removeAll(ColeccionEnt c) {
        PilaEnt temp = new PilaEnt();
        int size = this.size();
        for (int i=0; i<size; i++){
            int elem = this.get();
            if (!c.contains(elem) || c.count(elem) == 0){
                temp.add(elem);
            } else {
                ColeccionEnt tempC = new PilaEnt();
                int cSize = c.size();
                for (int j=0; j<cSize; j++){
                    int cElem = c.get();
                    tempC.add(cElem);
                }
                c.addAll(tempC);
                c.remove(elem);
            }
        }
        while (temp.size() > 0){
            this.add(temp.get());
        }
    }

    @Override
    public void clear() {
        cima = -1;
    }

    @Override
    public int get() {
        if (cima < 0) throw new RuntimeException("La pila está vacía");
        int elem = pila[cima];
        cima--;
        return elem;
    }

    @Override
    public String toString(){
        String str = "[ ";
        for (int i=0; i<=cima; i++){
            str += pila[i] + " ";
        }
        return str + "]";
    }
}
