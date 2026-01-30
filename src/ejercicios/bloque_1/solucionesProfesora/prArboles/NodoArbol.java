package ejercicios.bloque_1.solucionesProfesora.prArboles;

import java.util.ArrayList;
import java.util.List;
public class NodoArbol<T>{
    private final T valor;
    private final List<NodoArbol<T>> hijos = new ArrayList<>();

    public NodoArbol(T valor){
        this.valor = valor;
    }

    public T valor() {
        return valor;
    }

    public List<NodoArbol<T>> hijos(){
        return hijos;
    }
    public void nuevoHijo(NodoArbol<T> hijo){
        hijos.add(hijo);
    }
    public boolean esHoja(){
        return hijos.size()==0;
    }

   /* private void descendientes(List<T> lista){
        lista.add(valor);
        for (NodoArbol<T> hijo:hijos){
            hijo.descendientes(lista);
        }
    }


    public List<T> descendientes(){
        var lista = new ArrayList<T>();
        descendientes(lista);
        return lista;
    }
    */


    public List<T> descendientes(){
        List<T> lista = new ArrayList<>();
        lista.add(valor);
        if (hijos.size()>0){
            for (NodoArbol<T> nodo:hijos){
                lista.addAll(nodo.descendientes());
            }
        }
        return lista;
    }
    public boolean esDescendiente(T hijo){
        return descendientes().contains(hijo);
    }

}
