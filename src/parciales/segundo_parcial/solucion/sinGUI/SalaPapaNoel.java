package parciales.segundo_parcial.solucion.sinGUI;

import java.util.Random;

import static parciales.segundo_parcial.solucion.sinGUI.Hebras.log;

class SalaPapaNoel {
    private Random r = new Random();
    
    // Variables de estado para sincronización
    private CartaPapaNoel cartaEntregada = null;  // Carta que el niño ha entregado
    private boolean regaloEntregado = false;       // Indica si el regalo ha sido entregado
    private boolean hayNinoEsperando = false;      // Indica si hay un niño esperando

    /**
     * Método llamado por el niño para entregar su carta y esperar su regalo.
     * El niño se bloquea hasta que Papá Noel le entregue su regalo.
     */
    public synchronized void entregoCartaEsperoRegalo(CartaPapaNoel carta) throws InterruptedException {
        
        // Esperar a que no haya otro niño siendo atendido
        while (hayNinoEsperando) {
            wait();
        }
        
        // Ahora este niño entra a ser atendido
        hayNinoEsperando = true;
        
        log("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t[" + carta.nombre() + "]: quiero entregar mi carta a Papá Noel");
        
        // Entregar la carta a Papá Noel
        cartaEntregada = carta;
        regaloEntregado = false;
        
        // Despertar a Papá Noel (que está esperando una carta)
        notifyAll();
        
        log("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t[" + carta.nombre() + "]: Papá Noel soy " + carta.nombre() + " quiero " + carta.regalo());
        
        // Esperar a que Papá Noel entregue el regalo
        while (!regaloEntregado) {
            wait();
        }
        
        log("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t[" + carta.nombre() + "]: Gracias Papá Noel!!!");
        
        // El niño ya fue atendido, liberar la sala
        hayNinoEsperando = false;
        cartaEntregada = null;
        
        // Notificar a otros niños que pueden entrar
        notifyAll();
        
        Thread.sleep(r.nextInt(300));
    }

    /**
     * Método llamado por Papá Noel para esperar a que un niño le entregue una carta.
     * Papá Noel se bloquea hasta que hay una carta disponible.
     */
    public synchronized CartaPapaNoel esperoCarta() throws InterruptedException {
        
        // Esperar hasta que un niño entregue una carta
        while (cartaEntregada == null) {
            wait();
        }
        
        CartaPapaNoel carta = cartaEntregada;
        log("[Papá Noel]: " + carta.nombre() + " quiere " + carta.regalo() + ".");
        
        Thread.sleep(r.nextInt(300));
        
        return carta;
    }

    /**
     * Método llamado por Papá Noel para entregar el regalo al niño.
     * Despierta al niño que está esperando su regalo.
     */
    public synchronized void entregoRegalo(CartaPapaNoel carta) throws InterruptedException {
        log("[Papá Noel]: entrego " + carta.regalo() + " a " + carta.nombre() + ".");
        
        // Marcar que el regalo ha sido entregado
        regaloEntregado = true;
        
        // Despertar al niño que está esperando su regalo
        notifyAll();
        
        Thread.sleep(r.nextInt(300));
    }
}

