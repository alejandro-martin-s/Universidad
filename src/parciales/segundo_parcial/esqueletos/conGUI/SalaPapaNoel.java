package parciales.segundo_parcial.esqueletos.conGUI;

import java.util.Random;

class SalaPapaNoel {
    private final Random r = new Random();

    /**
     * Metodo llamado por el nino para entregar su carta y esperar su regalo.
     * TODO: Implementar la sincronizacion
     */
    public void entregoCartaEsperoRegalo(CartaPapaNoel carta, Panel panel) throws InterruptedException {
        panel.escribeNino(carta.nombre(), "quiero entregar mi carta a Papa Noel");

        panel.escribeNino(carta.nombre(), "Papa Noel soy " + carta.nombre() + " quiero " + carta.regalo());

        panel.escribeNino(carta.nombre(), "Gracias Papa Noel!!!");

        Thread.sleep(r.nextInt(300));
    }

    /**
     * Metodo llamado por Papa Noel para esperar a que un nino le entregue una carta.
     * TODO: Implementar la sincronizacion
     */
    public CartaPapaNoel esperoCarta(Panel panel) throws InterruptedException {
        panel.escribePapaNoel(".... quiere ....");
        Thread.sleep(r.nextInt(300));

        return null;
    }

    /**
     * Metodo llamado por Papa Noel para entregar el regalo al nino.
     * TODO: Implementar la sincronizacion
     */
    public synchronized void entregoRegalo(CartaPapaNoel carta, Panel panel) throws InterruptedException {
        panel.escribePapaNoel("entrego " + carta.regalo() + " a " + carta.nombre() + ".");
        Thread.sleep(r.nextInt(300));
    }
}
