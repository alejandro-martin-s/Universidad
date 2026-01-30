package practicas.practica_02.prAsignatura;

import java.util.*;

public class Grafo<T> {
    private Map<T, Set<T>> listaAdy;

    public Grafo() {
        listaAdy = new HashMap<>();
    }

    /**
     * @param nodo
     * Inserta un nuevo nodo en el grafo. Si el nodo ya está no hace nada.
     */
    public void nuevoNodo(T nodo) {
        if (!listaAdy.containsKey(nodo)) {
            listaAdy.put(nodo, new HashSet<>());
        }
    }

    /**
     * @param org
     * @param dest
     * Añade una nueva arista al grafo.
     * Si la arista ya está no hace nada
     * Si los nodos org o dest no están en el grafo lanza la excepción GrafoException.
     */
    public void nuevaArista(T org, T dest) {
        if (!listaAdy.containsKey(org)) {
            throw new GrafoException("El nodo origen no está en el grafo");
        }
        if (!listaAdy.containsKey(dest)) {
            throw new GrafoException("El nodo destino no está en el grafo");
        }
        listaAdy.get(org).add(dest);
    }

    /**
     * @param nodo
     * @return los sucesores directos de nodo en el grafo
     * si el nodo no está en el grafo lanza una excepción GrafoException
     */
    public Set<T> vecinos(T nodo) {
        if (!listaAdy.containsKey(nodo)) {
            throw new GrafoException("El nodo no está en el grafo");
        }
        return new HashSet<>(listaAdy.get(nodo));
    }

    /**
     * @param org
     * @param dest
     * @return si org->dest es una arista del grafo
     * lanza una excepción si alguno de los dos nodos no está en el grafo
     */
    public boolean existe(T org, T dest) {
        if (!listaAdy.containsKey(org)) {
            throw new GrafoException("El nodo origen no está en el grafo");
        }
        if (!listaAdy.containsKey(dest)) {
            throw new GrafoException("El nodo destino no está en el grafo");
        }
        return listaAdy.get(org).contains(dest);
    }

    /**
     * @param nodo
     * Elimina el nodo y todas las aristas en las que está del grafo
     * Si el nodo no está en grafo, no hace nada
     */
    public void eliminaNodo(T nodo) {
        if (listaAdy.containsKey(nodo)) {
            // Eliminar el nodo
            listaAdy.remove(nodo);
            // Eliminar todas las aristas que apuntan a este nodo
            for (Set<T> vecinos : listaAdy.values()) {
                vecinos.remove(nodo);
            }
        }
    }

    public Set<T> nodos() {
        return new HashSet<>(listaAdy.keySet());
    }

    public void mostrarGrafo() {
        for (Map.Entry<T, Set<T>> entrada : listaAdy.entrySet()) {
            T nodo = entrada.getKey();
            Set<T> vecinos = entrada.getValue();
            for (T vecino : vecinos) {
                System.out.println(nodo + " → " + vecino);
            }
        }
    }
}
