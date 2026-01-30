package ejercicios.bloque_1.prColeccion;

import java.util.ArrayList;
import java.util.List;

public class Pila<T> implements Coleccion<T> {
    private List<T> elementos;

    public Pila() {
        elementos = new ArrayList<>();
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
        return elementos.remove(elementos.size() - 1);
    }

    @Override
    public Object[] toArray() {
        return elementos.toArray();
    }

    @Override
    public String toString() {
        return "Pila(" + elementos.toString() + ")";
    }
}
