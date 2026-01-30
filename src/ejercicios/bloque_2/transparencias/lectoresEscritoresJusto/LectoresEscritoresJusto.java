package ejercicios.bloque_2.transparencias.lectoresEscritoresJusto;

import java.util.Random;
import static ejercicios.bloque_2.transparencias.Hebras.log;
import static ejercicios.bloque_2.transparencias.Hebras.thread;

class ControlBaseDatos {
    private int nLectores = 0;
    private boolean escribiendo = false;
    private int nEscritores = 0;

    public synchronized void entraLector(int id) throws InterruptedException {
        while (escribiendo || nEscritores > 0) wait();
        nLectores++;
        log("Lector " + id + " entra en la BD. Hay " + nLectores + " lectores");
    }
    
    public synchronized void saleLector(int id) {
        nLectores--;
        if (nLectores == 0) notifyAll();
        log("Lector " + id + " sale de la BD. Hay " + nLectores + " lectores");
    }
    
    public synchronized void entraEscritor(int id) throws InterruptedException {
        nEscritores++;
        while (nLectores > 0 || escribiendo) wait();
        log("             Escritor " + id + " entra en la BD. Hay " + nLectores + " lectores");
        escribiendo = true;
    }
    
    public synchronized void saleEscritor(int id) {
        escribiendo = false;
        nEscritores--;
        notifyAll();
        log("             Escritor " + id + " sale de la BD. Hay " + nLectores + " lectores");
    }
}

public class LectoresEscritoresJusto {
    static Random r = new Random();
    
    public static void codigoLector(ControlBaseDatos ctr, int id) {
        while (true) {
            try {
                Thread.sleep(r.nextInt(1000));
                ctr.entraLector(id);
                Thread.sleep(r.nextInt(200));
                ctr.saleLector(id);
            } catch (InterruptedException exception) {
            }
        }
    }
    
    public static void codigoEscritor(ControlBaseDatos ctr, int id) {
        while (true) {
            try {
                Thread.sleep(r.nextInt(1000));
                ctr.entraEscritor(id);
                Thread.sleep(r.nextInt(200));
                ctr.saleEscritor(id);
            } catch (InterruptedException exception) {
            }
        }
    }
    
    public static void main(String[] args) {
        final int NL = 10;
        final int NE = 3;
        ControlBaseDatos ctr = new ControlBaseDatos();
        Thread[] lector = new Thread[NL];
        Thread[] escritor = new Thread[NE];
        for (int i = 0; i < NL; i++) {
            int finalI = i;
            lector[i] = thread(() -> codigoLector(ctr, finalI));
        }
        for (int i = 0; i < NE; i++) {
            int finalI = i;
            escritor[i] = thread(() -> codigoEscritor(ctr, finalI));
        }
    }
}