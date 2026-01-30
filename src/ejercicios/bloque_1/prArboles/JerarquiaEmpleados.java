package ejercicios.bloque_1.prArboles;

import java.util.*;


public class JerarquiaEmpleados {
    private NodoArbol<Empleado> raiz;

    public JerarquiaEmpleados(Empleado ceo){
        this.raiz = new NodoArbol<>(ceo);
    }

    public NodoArbol<Empleado> director() {
        return raiz;
    }
    
    public void nuevoEmpleado(NodoArbol<Empleado> jefe,Empleado subordinado ){
        NodoArbol<Empleado> nuevoNodo = new NodoArbol<>(subordinado);
        jefe.nuevoHijo(nuevoNodo);
    }

    private void imprimeJerarquia(NodoArbol<Empleado> nodo,int nivel){
        // Imprimir la indentación
        for (int i = 0; i < nivel; i++) {
            System.out.print("  ");
        }
        System.out.println("*" + nodo.valor());
        
        // Imprimir recursivamente los hijos
        for (NodoArbol<Empleado> hijo : nodo.hijos()) {
            imprimeJerarquia(hijo, nivel + 1);
        }
    }
    
    public void imprimeJerarquia(){
        imprimeJerarquia(raiz, 0);
    }
    
    public int numEmpleados(){
        return 1 + raiz.descendientes().size();
    }

    public List<Empleado> empleados(){
        List<Empleado> resultado = new ArrayList<>();
        resultado.add(raiz.valor());
        resultado.addAll(raiz.descendientes());
        return resultado;
    }

}


