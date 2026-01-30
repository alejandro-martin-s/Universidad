package ejercicios.bloque_1.prColeccion;

import java.util.LinkedHashSet;
import java.util.Set;

public class Conjunto<T> implements Coleccion<T> {
    private Set<T> elementos;

    public Conjunto() {
        elementos = new LinkedHashSet<>();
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
        return contains(elem) ? 1 : 0;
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
        T elem = elementos.iterator().next();
        elementos.remove(elem);
        return elem;
    }

    @Override
    public Object[] toArray() {
        return elementos.toArray();
    }

    @Override
    public String toString() {
        return "Conjunto(" + elementos.toString() + ")";
    }
}
