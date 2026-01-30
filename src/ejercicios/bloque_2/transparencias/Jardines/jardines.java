package ejercicios.bloque_2.transparencias.Jardines;
import static ejercicios.bloque_2.transparencias.Hebras.*;

class Jardin {
    private int cont = 0;
    
    public synchronized void inc() {
        cont++;
    }
    
    public int cont() {
        return cont;
    }
}

public class jardines {
    public static void main(String[] args) {
        Jardin j = new Jardin();
        Runnable codigoPuerta = () -> {
            for (int i = 0; i < 10000; i++) {
                j.inc();
            }
        };

        Thread puerta1 = thread(codigoPuerta);
        Thread puerta2 = thread(codigoPuerta);
        try {
            puerta1.join();
            puerta2.join();
        } catch (InterruptedException ie) {
        }
        log(j.cont());
    }
}