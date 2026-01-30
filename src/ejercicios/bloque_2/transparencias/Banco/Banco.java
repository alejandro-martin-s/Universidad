package ejercicios.bloque_2.transparencias.Banco;
import static ejercicios.bloque_2.transparencias.Hebras.*;
import java.util.*;

class BancoInterno {
    private List<String> transferencia = new ArrayList<>();
    
    private void logTrans(String nombre, int cant) {
        synchronized (transferencia) {
            transferencia.add("Transferencia a " + nombre + " de " + cant + " euros");
        }
    }

    public void imprimeTrans() {
        log(transferencia.size());
    }

    public void transferencia(Cuenta origen, Cuenta destino, int cant) {
        var c1 = origen;
        var c2 = destino;
        if (destino.id < origen.id) {
            c1 = destino;
            c2 = origen;
        }
        synchronized (c1) {
            synchronized (c2) {
                origen.extrae(cant);
                destino.ingresa(cant);
            }
        }
    }
    
    class Cuenta {
        private String nombre;
        private int saldo;
        private int id;
        
        public Cuenta(String nombre, int saldoInicial, int id) {
            this.nombre = nombre;
            this.saldo = saldoInicial;
            this.id = id;
        }
        
        public synchronized void ingresa(int cant) {
            saldo += cant;
            if (cant > 100) logTrans(nombre, cant);
        }
        
        public synchronized void extrae(int cant) {
            saldo -= cant;
        }

        public int saldo() {
            return saldo;
        }
        
        public int id() {
            return id;
        }
    }
}

public class Banco {
    public static void main(String[] args) {
        BancoInterno b = new BancoInterno();
        BancoInterno.Cuenta c1 = b.new Cuenta("Pepe", 200, 0);
        BancoInterno.Cuenta c2 = b.new Cuenta("Juan", 200, 1);
        
        Thread h1 = thread(() -> {
            for (int i = 0; i < 100000; i++) {
                b.transferencia(c1, c2, 1);
            }
        });
        Thread h2 = thread(() -> {
            for (int i = 0; i < 100000; i++) {
                b.transferencia(c2, c1, 1);
            }
        });
        try {
            h1.join();
            h2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        log("Saldo c1: " + c1.saldo());
        log("Saldo c2: " + c2.saldo());
        System.out.println("Fin del programa");
    }
}