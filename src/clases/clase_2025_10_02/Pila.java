package clases.clase_2025_10_02;

public class Pila<T> implements Coleccion<T> {
    int cima = -1;
    T[] pila = (T[]) new Object[10];
    @Override
    public int size() {
        return cima + 1;
    }

    @Override
    public boolean contains(T elem) {
        for (int i=0; i<=cima; i++){
            if (pila[i].equals(elem)) return true;
        }
        return false;
    }

    @Override
    public int count(T elem) {
        int veces = 0;
        for (int i=0; i<=cima; i++)
            if (pila[i].equals(elem)) veces++;
        return veces;
    }

    @Override
    public void add(T elem) {
        if (cima >= pila.length - 1){
            T[] nuevaPila = (T[]) new Object[pila.length * 2];
            for (int i=0; i<=cima; i++){
                nuevaPila[i] = pila[i];
            }
            pila = nuevaPila;
        }
        cima++;
        pila[cima] = elem;
    }

    @Override
    public void addAll(Coleccion<T> c) {
        Pila<T> temp = new Pila<>();
        int size = c.size();
        for (int i=0; i<size; i++){
            T elem = c.get();
            temp.add(elem);
        }
        for (int i=0; i<size; i++){
            T elem = temp.get();
            this.add(elem);
        }
    }

    @Override
    public void remove(T elem) {
        Pila<T> temp = new Pila<>();
        boolean eliminado = false;
        while (cima >= 0){
            T actual = this.get();
            if (!eliminado && actual.equals(elem)){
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
    public void removeAll(Coleccion<T> c) {
        Pila<T> temp = new Pila<>();
        int size = this.size();
        for (int i=0; i<size; i++){
            T elem = this.get();
            if (c.count(elem) == 0){
                temp.add(elem);
            } else {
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
    public T get() {
        if (cima < 0) throw new RuntimeException("La pila está vacía");
        T elem = pila[cima];
        cima--;
        return elem;
    }
}
