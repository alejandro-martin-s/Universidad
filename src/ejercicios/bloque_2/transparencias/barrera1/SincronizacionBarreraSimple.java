package ejercicios.bloque_2.transparencias.barrera1;
import java.util.*;
import static ejercicios.bloque_2.transparencias.Hebras.*;

class Barrera {
    private int n;
    private int contador = 0;
    
    public Barrera(int n) {
        this.n = n;
    }
    
    public synchronized void barrera(int id) throws InterruptedException {
        contador++;
        log("Hebra " + id + " llega a la barrera (" + contador + "/" + n + ")");
        if (contador < n) {
            wait();
        } else {
            log("Última hebra " + id + " despierta a todas");
            notifyAll();
        }
    }
}

public class SincronizacionBarreraSimple {
    public static void main(String[] args) {
        Random r = new Random();
        int N = 10;
        Barrera b = new Barrera(N);
        for (int i = 0; i < N; i++) {
            int finalI = i;
            thread(() -> {
                try {
                    log("Inicio de la ejecución");
                    Thread.sleep(r.nextInt(2000));
                    b.barrera(finalI);
                    log("Fin de la ejecución");
                } catch (InterruptedException ie) {
                }
            });
        }
    }
}