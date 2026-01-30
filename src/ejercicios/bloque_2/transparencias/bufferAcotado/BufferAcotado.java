package ejercicios.bloque_2.transparencias.bufferAcotado;

import java.util.Random;
import static ejercicios.bloque_2.transparencias.Hebras.*;

class Buffer {
    private int[] buffer = new int[10];
    private int i = 0; // índice escritor
    private int j = 0; // índice lector
    private int numElem = 0;

    public synchronized void almacena(int dato) throws InterruptedException {
        while (numElem == buffer.length) wait();
        buffer[i] = dato;
        i = (i + 1) % buffer.length;
        numElem++;
        notify();
    }

    public synchronized int extrae() throws InterruptedException {
        while (numElem == 0) wait();
        int dato = buffer[j];
        j = (j + 1) % buffer.length;
        numElem--;
        notify();
        return dato;
    }
}

public class BufferAcotado {
    public static void main(String[] args) {
        Random r = new Random();
        Buffer b = new Buffer();
        Thread productor = thread(() -> {
            for (int i = 0; i < 100; i++) {
                try {
                    Thread.sleep(r.nextInt(100));
                    b.almacena(i);
                    log("Producido: " + i);
                } catch (InterruptedException exc) {
                }
            }
        });
        Thread consumidor = thread(() -> {
            for (int i = 0; i < 100; i++) {
                try {
                    int dato = b.extrae();
                    log("Consumido: " + dato);
                    Thread.sleep(r.nextInt(100));
                } catch (InterruptedException exc) {
                }
            }
        });
        try {
            productor.join();
            consumidor.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        log("Fin del programa");
    }
}