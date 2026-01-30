package ejercicios.bloque_1.solucionesProfesora.prColeccion;

import java.util.Iterator;

public class Principal {
    public static void main(String[] args) {
        Pila<String> pila = new Pila<>();
        pila.add("Platero","es","pequeño");
        System.out.println(pila);
        String cadena = pila.get();
        System.out.println(pila);
        Coleccion<String> bolsa = new Bolsa<>();
        bolsa.add("Platero","es","pequeño");
        System.out.println(bolsa);
        bolsa.addAll(pila);
        System.out.println(bolsa);
        String elem = bolsa.get();
        System.out.println(elem+" "+bolsa);
        elem= pila.get();
        System.out.println(elem+" "+pila);
        Coleccion<String> conjunto = new Conjunto<>();
        conjunto.add("peludo","suave");
        conjunto.addAll(bolsa);
        System.out.println(conjunto);
        conjunto.addAll(pila);
        System.out.println(conjunto);
        pila.add("peludo");
        System.out.println(pila);
        conjunto.removeAll(pila);
        System.out.println(conjunto);
        System.out.println("****************");
        for (String str:bolsa){
            System.out.println(str);
        }
        System.out.println("****************");
        for (String str:conjunto){
            System.out.println(str);
        }

        Iterator<String> iter = conjunto.iterator();
        while (iter.hasNext()){
            System.out.println(iter.next());
        }
    }

}
