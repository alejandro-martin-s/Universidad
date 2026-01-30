package parciales.segundo_parcial.esqueletos.sinGUI;

import java.util.Random;

public class Nino implements Runnable {
    private final SalaPapaNoel sala;
    private final String nombre;
    private final String regalo;
    private static final Random r = new Random();

    public Nino(SalaPapaNoel sala, String nombre, String regalo) {
        this.sala = sala;
        this.nombre = nombre;
        this.regalo = regalo;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(r.nextInt(1000));
            sala.entregoCartaEsperoRegalo(new CartaPapaNoel(nombre, regalo));
        } catch (InterruptedException ie) {
            Thread.currentThread().interrupt();
        }
    }
}
