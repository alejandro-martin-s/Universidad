package clases.clase_2025_10_02;

import java.util.Random;

public class Principal {
    public static void main(String[] args) {
        Random r = new Random();
        ColeccionEnt bolsa = new BolsaEnt(10);
        BolsaEnt otra = new BolsaEnt(10);
        ColeccionEnt pila = new PilaEnt();
        for (int i=0; i<20; i++){
            int v = r.nextInt(10);
            System.out.println(v);
            pila.add(v);
        }
        System.out.println(pila);
        Coleccion<Integer> otraPila = new Pila<>();
    }
}
