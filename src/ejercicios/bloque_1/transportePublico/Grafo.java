package ejercicios.bloque_1.transportePublico;

import java.util.*;

public class Grafo<T> {
    private Map<T, Map<T, Integer>> adyacencia;

    public Grafo() {
        this.adyacencia = new HashMap<>();
    }

    public void nuevoNodo(T n) {
        adyacencia.putIfAbsent(n, new HashMap<>());
    }

    public void nuevaArista(T a, T b, int label) {
        if (!adyacencia.containsKey(a)) {
            throw new GrafoException("El nodo origen no existe: " + a);
        }
        if (!adyacencia.containsKey(b)) {
            throw new GrafoException("El nodo destino no existe: " + b);
        }
        // Grafo no dirigido: A->B y B->A
        adyacencia.get(a).put(b, label);
        adyacencia.get(b).put(a, label);
    }

    public Set<T> nodos() {
        return adyacencia.keySet();
    }

    public Map<T, Integer> vecinos(T n) {
        if (!adyacencia.containsKey(n)) {
            throw new GrafoException("El nodo no existe: " + n);
        }
        return adyacencia.get(n);
    }

    public boolean existe(T orig, T dest) {
        if (!adyacencia.containsKey(orig) || !adyacencia.containsKey(dest)) {
            throw new GrafoException("Uno de los nodos no existe");
        }
        return adyacencia.get(orig).containsKey(dest);
    }

    public void eliminaNodo(T n) {
        if (!adyacencia.containsKey(n)) {
            return; // Si no está, no hace nada
        }
        // Eliminar referencias a n en otros nodos
        for (T vecino : adyacencia.get(n).keySet()) {
            adyacencia.get(vecino).remove(n);
        }
        // Eliminar el nodo
        adyacencia.remove(n);
    }

    public void mostrarGrafo() {
        for (T nodo : adyacencia.keySet()) {
            System.out.println(nodo + " -> " + adyacencia.get(nodo));
        }
    }
}
