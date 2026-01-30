package ejercicios.bloque_2.transparencias.productorConsumidorSimple;

import static ejercicios.bloque_2.transparencias.Hebras.*;

class Variable {
    private int valor;
    private boolean hayDato = false;
    
    // CS-productor: no puede almacenar si el buffer está lleno
    // CS-consumidor: no puede extraer si el buffer está vacío
    public synchronized void almacena(int v) throws InterruptedException {
        while (hayDato) wait();
        valor = v;
        hayDato = true;
        notify();
    }

    public synchronized int extrae() throws InterruptedException {
        while (!hayDato) wait();
        int v = valor;
        hayDato = false;
        notify();
        return v;
    }
}

public class ProductorConsumidorSimple {
    public static void main(String[] args) {
        Variable v = new Variable();
        Thread productor = thread(() -> {
            for (int i = 0; i < 100; i++) {
                try {
                    v.almacena(i);
                } catch (InterruptedException ie) {
                }
            }
        });
        Thread consumidor = thread(() -> {
            for (int i = 0; i < 100; i++) {
                try {
                    System.out.println(v.extrae());
                } catch (InterruptedException ie) {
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