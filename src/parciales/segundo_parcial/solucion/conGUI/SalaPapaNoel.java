package parciales.segundo_parcial.solucion.conGUI;

import java.util.Random;

/**
 * Monitor que sincroniza la interaccion entre Papa Noel y los ninos.
 * Implementa el patron productor-consumidor con sincronizacion mediante wait/notify.
 */
class SalaPapaNoel {
    private final Random r = new Random();

    // Variables de estado para sincronizacion
    private CartaPapaNoel cartaEntregada = null;  // Carta que el nino ha entregado
    private boolean regaloEntregado = false;       // Indica si el regalo ha sido entregado
    private boolean hayNinoEsperando = false;      // Indica si hay un nino esperando

    /**
     * Metodo llamado por el nino para entregar su carta y esperar su regalo.
     * El nino se bloquea hasta que Papa Noel le entregue su regalo.
     */
    public synchronized void entregoCartaEsperoRegalo(CartaPapaNoel carta, Panel panel) throws InterruptedException {

        // Esperar a que no haya otro nino siendo atendido
        while (hayNinoEsperando) {
            wait();
        }

        // Ahora este nino entra a ser atendido
        hayNinoEsperando = true;

        panel.escribeNino(carta.nombre(), "quiero entregar mi carta a Papa Noel");

        // Entregar la carta a Papa Noel
        cartaEntregada = carta;
        regaloEntregado = false;

        // Despertar a Papa Noel (que esta esperando una carta)
        notifyAll();

        panel.escribeNino(carta.nombre(), "Papa Noel soy " + carta.nombre() + " quiero " + carta.regalo());

        // Esperar a que Papa Noel entregue el regalo
        while (!regaloEntregado) {
            wait();
        }

        panel.escribeNino(carta.nombre(), "Gracias Papa Noel!!!");

        // El nino ya fue atendido, liberar la sala
        hayNinoEsperando = false;
        cartaEntregada = null;

        // Notificar a otros ninos que pueden entrar
        notifyAll();

        Thread.sleep(r.nextInt(300));
    }

    /**
     * Metodo llamado por Papa Noel para esperar a que un nino le entregue una carta.
     * Papa Noel se bloquea hasta que hay una carta disponible.
     */
    public synchronized CartaPapaNoel esperoCarta(Panel panel) throws InterruptedException {

        // Esperar hasta que un nino entregue una carta
        while (cartaEntregada == null) {
            wait();
        }

        CartaPapaNoel carta = cartaEntregada;
        panel.escribePapaNoel(carta.nombre() + " quiere " + carta.regalo() + ".");

        Thread.sleep(r.nextInt(300));

        return carta;
    }

    /**
     * Metodo llamado por Papa Noel para entregar el regalo al nino.
     * Despierta al nino que esta esperando su regalo.
     */
    public synchronized void entregoRegalo(CartaPapaNoel carta, Panel panel) throws InterruptedException {
        panel.escribePapaNoel("entrego " + carta.regalo() + " a " + carta.nombre() + ".");

        // Marcar que el regalo ha sido entregado
        regaloEntregado = true;

        // Despertar al nino que esta esperando su regalo
        notifyAll();

        Thread.sleep(r.nextInt(300));
    }
}
