package ejercicios.bloque_1.solucionesProfesora.prArboles;

import java.util.List;

public class JerarquiaEmpleados {
    private NodoArbol<Empleado> raiz;

    public JerarquiaEmpleados(Empleado ceo){
        raiz = new NodoArbol<>(ceo);
    }

    public NodoArbol<Empleado> director() {
        return raiz;
    }
    public void nuevoEmpleado(NodoArbol<Empleado> jefe, Empleado subordinado ){
        jefe.nuevoHijo(new NodoArbol<>(subordinado));
    }

    private void imprimeJerarquia(NodoArbol<Empleado> nodo, int nivel){
        System.out.println(" ".repeat(nivel*2)+"*"+nodo.valor());
        for (NodoArbol<Empleado> hijo:nodo.hijos()){
            imprimeJerarquia(hijo,nivel+1);
        }
    }
    public void imprimeJerarquia(){
        imprimeJerarquia(raiz,0);
    }
    public int numEmpleados(){
       return raiz.descendientes().size();
    }



    public List<Empleado> empleados(){
        return raiz.descendientes();
    }

}


