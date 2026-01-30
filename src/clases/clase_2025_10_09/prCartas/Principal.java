package clases.clase_2025_10_09.prCartas;

import java.util.Iterator;

public class Principal {
    public static void main(String[] args) {
        Mazo m = new Mazo();
        System.out.println(m);
        m.barajar();
        System.out.println(m);
        System.out.println("Reparto 5 cartas");
        for (int i=0; i<5;i++) {
            System.out.print(m.extraer(0)+" ");
        }
        System.out.println();
        System.out.println(m);
        Iterator<Carta> it = m.iterator();
        while (it.hasNext()){
            System.out.println(it.next());
        }
        for (Carta c:m){
            System.out.println(c);
        }
        Carta c = m.primera();
        System.out.println("La primera carta del mazo es "+c);
        m.incluir(c);
        System.out.println(m);
        m.ordenar();
        System.out.println(m);
        m.ordenarAlReves();
        System.out.println(m);
    }
}
