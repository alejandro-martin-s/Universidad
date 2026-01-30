package ejercicios.bloque_1.prArboles;

import java.util.*;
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
        return hijos.isEmpty();
    }

    public List<T> descendientes(){
        List<T> resultado = new ArrayList<>();
        for (NodoArbol<T> hijo : hijos) {
            resultado.add(hijo.valor);
            resultado.addAll(hijo.descendientes());
        }
        return resultado;
    }
    
    public boolean esDescendiente(T v){
        for (NodoArbol<T> hijo : hijos) {
            if (hijo.valor.equals(v)) {
                return true;
            }
            if (hijo.esDescendiente(v)) {
                return true;
            }
        }
        return false;
    }

}
