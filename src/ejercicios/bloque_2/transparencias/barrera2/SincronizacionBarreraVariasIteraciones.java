package ejercicios.bloque_2.transparencias.barrera2;

import java.util.Random;
import static ejercicios.bloque_2.transparencias.Hebras.log;
import static ejercicios.bloque_2.transparencias.Hebras.thread;

class Barrera {
    private int n;
    private int contador = 0;
    private int iteracion = 0;
    
    public Barrera(int n) {
        this.n = n;
    }
    
    public synchronized void barrera(int id) throws InterruptedException {
        int miIteracion = iteracion;
        contador++;
        log("Hebra " + id + " llega a la barrera (iteración " + miIteracion + ", " + contador + "/" + n + ")");
        
        if (contador < n) {
            while (iteracion == miIteracion) {
                wait();
            }
        } else {
            log("Última hebra " + id + " despierta a todas (iteración " + miIteracion + ")");
            contador = 0;
            iteracion++;
            notifyAll();
        }
    }
}

public class SincronizacionBarreraVariasIteraciones {
    public static void main(String[] args) {
        Random r = new Random();
        int N = 10;
        Barrera b = new Barrera(N);
        for (int i = 0; i < N; i++) {
            int finalI = i;
            thread(() -> {
                try {
                    for (int j = 0; j < 4; j++) {
                        log("Inicio de la ejecución " + j);
                        Thread.sleep(r.nextInt(200));
                        b.barrera(finalI);
                        log("Fin de la ejecución " + j);
                    }
                } catch (InterruptedException ie) {
                }
            });
        }
    }
}