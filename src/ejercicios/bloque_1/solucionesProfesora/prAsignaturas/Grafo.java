package ejercicios.bloque_1.solucionesProfesora.prAsignaturas;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Grafo<T> {
    private Map<T,Set<T>> listaAdy = new HashMap<>();

    /**
     *
     * @param nodo
     * Inserta un nuevo nodo en el grafo. Si el nodo ya está no hace nada.
     */
    public void nuevoNodo(T nodo){
        if (!listaAdy.containsKey(nodo)){
            listaAdy.put(nodo,new HashSet<>());
        }
    }

    /**
     *
     * @param org
     * @param dest
     * Añade una nueva arista al grafo.
     * Si la arista ya está no hace nada
     * Si los nodos org o dest no están en el grafo lanza la excepción GrafoException.
     */
    public void nuevaArista(T org, T dest){
        if (!listaAdy.containsKey(org)||!listaAdy.containsKey(dest)) throw new GrafoException("No se puede añadir la arista");
        listaAdy.get(org).add(dest);
    }

    /**
     *
     * @param nodo
     * @return los sucesores directos de nodo en el grafo
     * si el nodo no está en el grafo lanza una excepción GrafoException
     */
    public Set<T> vecinos(T nodo){
        if (!listaAdy.containsKey(nodo)) throw new GrafoException(nodo+" no está en el grafo");
        return listaAdy.get(nodo);
    }

    /**
     *
     * @param org
     * @param dest
     * @return si org->dest es una arista del grafo
     * lanza una excepción si alguno de los dos nodos no está en el grafo
     */
    public boolean existe(T org, T dest){
        if (!listaAdy.containsKey(org)||!listaAdy.containsKey(dest)) throw new GrafoException(org+" o "+dest+" no está en el grafo");
        return listaAdy.get(org).contains(dest);
    }

    /**
     *
     * @param nodo
     * Elimina el nodo y todas las aristas en las que está del grafo
     * Si el nodo no está en grafo, no hace nada
     */
    public void eliminaNodo(T nodo){
        if (listaAdy.containsKey(nodo)){
            listaAdy.remove(nodo);
            listaAdy.keySet().stream().forEach(n->listaAdy.get(n).remove(nodo));
        }
    }
    public Set<T> nodos(){
        return listaAdy.keySet();
    }
    private void mostrarNodo(T nodo){
        if (listaAdy.get(nodo).isEmpty()) System.out.println(nodo);
        else
            listaAdy.get(nodo).stream().forEach(n->{
               System.out.println(nodo+" ---> "+n);
             });
    }
    public void mostrarGrafo(){
        listaAdy.keySet().stream().forEach(this::mostrarNodo);
    }
}
