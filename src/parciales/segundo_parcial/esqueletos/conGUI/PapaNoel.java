package parciales.segundo_parcial.esqueletos.conGUI;

import java.util.Random;

public class PapaNoel implements Runnable {
    private final SalaPapaNoel sala;
    private final Panel panel;
    private final Random r = new Random();

    public PapaNoel(SalaPapaNoel sala, Panel panel) {
        this.sala = sala;
        this.panel = panel;
    }

    @Override
    public void run() {
        while (true) {
            try {
                CartaPapaNoel cartaPapaNoel = sala.esperoCarta(panel);
                Thread.sleep(r.nextInt(200)); // busca el regalo en el saco
                sala.entregoRegalo(cartaPapaNoel, panel);
            } catch (InterruptedException ie) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
