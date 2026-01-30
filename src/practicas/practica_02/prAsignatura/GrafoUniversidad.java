package practicas.practica_02.prAsignatura;

import java.util.HashSet;
import java.util.Set;

public class GrafoUniversidad {
    private Grafo<Asignatura> plan = new Grafo<>();

    /**
     * @param s
     * Añade una nueva asignatura al plan de estudios
     */
    public void nuevaAsig(Asignatura s) {
        plan.nuevoNodo(s);
    }

    /**
     * @param pre
     * @param s
     * añade un prerrequisito al plan de estudios
     * Si alguna de las dos asignaturas no está en el plan de estudios
     * imprime un mensaje por pantalla
     */
    public void nuevoPre(Asignatura pre, Asignatura s) {
        try {
            plan.nuevaArista(pre, s);
        } catch (GrafoException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * @param s
     * @return asignaturas que dependen de s (s es prerrequisito directo)
     */
    public Set<Asignatura> dependencias(Asignatura s) {
        try {
            return plan.vecinos(s);
        } catch (GrafoException e) {
            System.out.println("Error: " + e.getMessage());
            return new HashSet<>();
        }
    }

    /**
     * @param s
     * @return prerrequisitos directos e indirectos de la asignatura s
     */
    public Set<Asignatura> prerrequisitos(Asignatura s) {
        Set<Asignatura> visitados = new HashSet<>();
        Set<Asignatura> prerreqs = new HashSet<>();
        
        // Buscar todos los nodos que apuntan a s (prerrequisitos directos e indirectos)
        for (Asignatura asig : plan.nodos()) {
            Set<Asignatura> alcanzables = new HashSet<>();
            dfs(alcanzables, asig);
            if (alcanzables.contains(s) && !asig.equals(s)) {
                prerreqs.add(asig);
            }
        }
        
        return prerreqs;
    }

    /**
     * Algoritmo DFS para recorrer el grafo
     * @param visitados conjunto de nodos ya visitados
     * @param nodo nodo actual
     */
    private void dfs(Set<Asignatura> visitados, Asignatura nodo) {
        if (visitados.contains(nodo)) {
            return;
        }
        visitados.add(nodo);
        
        try {
            for (Asignatura vecino : plan.vecinos(nodo)) {
                dfs(visitados, vecino);
            }
        } catch (GrafoException e) {
            // Si hay error, simplemente ignoramos
        }
    }

    public void imprimeDependencias() {
        System.out.println("Grafo de asignaturas y prerrequisitos:");
        plan.mostrarGrafo();
    }
}
