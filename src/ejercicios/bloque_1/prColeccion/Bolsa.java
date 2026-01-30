package ejercicios.bloque_1.prColeccion;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Bolsa<T> implements Coleccion<T> {
    private List<T> elementos;
    private Random random;

    public Bolsa() {
        elementos = new ArrayList<>();
        random = new Random();
    }

    @Override
    public int size() {
        return elementos.size();
    }

    @Override
    public boolean contains(T elem) {
        return elementos.contains(elem);
    }

    @Override
    public int count(T elem) {
        int contador = 0;
        for (T e : elementos) {
            if (e == null ? elem == null : e.equals(elem)) {
                contador++;
            }
        }
        return contador;
    }

    @Override
    public void add(T elem) {
        elementos.add(elem);
    }

    @Override
    public void addAll(Coleccion<T> c) {
        Object[] arr = c.toArray();
        for (Object obj : arr) {
            @SuppressWarnings("unchecked")
            T elem = (T) obj;
            add(elem);
        }
    }

    @Override
    public void remove(T elem) {
        elementos.remove(elem);
    }

    @Override
    public void removeAll(Coleccion<T> c) {
        Object[] arr = c.toArray();
        for (Object obj : arr) {
            @SuppressWarnings("unchecked")
            T elem = (T) obj;
            remove(elem);
        }
    }

    @Override
    public void clear() {
        elementos.clear();
    }

    @Override
    public T get() {
        if (elementos.isEmpty()) {
            return null;
        }
        int index = random.nextInt(elementos.size());
        return elementos.remove(index);
    }

    @Override
    public Object[] toArray() {
        return elementos.toArray();
    }

    @Override
    public String toString() {
        return "Bolsa(" + elementos.toString() + ")";
    }
}
