package ejercicios.bloque_1.solucionesProfesora.prAsignaturas;

import java.util.HashSet;
import java.util.Set;

public class GrafoUniversidad {
    private Grafo<Asignatura> plan = new Grafo<>();

    /**
     *
     * @param s
     * Añade una nueva asignatura al plan de estudios
     */
    public void nuevaAsig(Asignatura s){
        plan.nuevoNodo(s);
    }

    /**
     *
     * @param pre
     * @param s
     * añade un prerrequisito al plan de estudios
     * Si alguna de las dos asignaturas no está en el plan de estudios
     * imprime un mensaje por pantalla
     */
    public void nuevoPre(Asignatura pre, Asignatura s){
        try{
            plan.nuevaArista(pre,s);
        }catch (GrafoException exc){
            System.out.println("No se puede incluir el prerrequisito");
        }
    }
    public Set<Asignatura> dependencias(Asignatura s){
        Set<Asignatura> set = null;
        try{
            set = plan.vecinos(s);
        } catch (GrafoException ex){
            System.out.println("La asignatura no está en el plan de estudios");
        }
        return set;
    }

    private void dfs(Set<Asignatura> visitados, Asignatura s){
        if (!visitados.contains(s)){
            visitados.add(s);
            for (Asignatura a:plan.nodos()){
                if (plan.existe(a,s))
                    dfs(visitados,a);
            }
        }
    }
    public Set<Asignatura> prerrequisitos(Asignatura s){
        if (!plan.nodos().contains(s)) System.out.println("La asignatura no está en el plan de estudios");
        Set<Asignatura> visitados = new HashSet<>();
        dfs(visitados,s);
        visitados.remove(s);
        return visitados;
    }
    public void imprimeDependencias(){
        plan.mostrarGrafo();
    }
}
