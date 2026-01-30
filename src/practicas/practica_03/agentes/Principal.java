package practicas.practica_03.agentes;

import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Principal {
    public static void main(String[] args) throws InterruptedException {
        int Dim = 5;
        int NAgentes = 4;
        Cuadricula cuadricula = new Cuadricula(Dim);
        Random r = new Random();

        ExecutorService executor = Executors.newFixedThreadPool(NAgentes);

        // Colocar agentes y lanzarlos
        for (int i = 1; i <= NAgentes; i++) {
            int x, y;
            Posicion pos;
            do {
                x = r.nextInt(Dim);
                y = r.nextInt(Dim);
                pos = new Posicion(x, y);
            } while (!cuadricula.posicionInicialAgente(i, pos));
            
            executor.execute(new Agente(i, x, y, cuadricula));
        }

        // Imprimir cuadrícula periódicamente
        int i = 0;
        while (true){
            System.out.println("-------------Movimiento "+i+"----------------");
            cuadricula.imprimir();
            i++;
            Thread.sleep(1000);
        }
    }
}
