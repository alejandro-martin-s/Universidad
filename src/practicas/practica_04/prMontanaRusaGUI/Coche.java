package practicas.practica_04.prMontanaRusaGUI;

import javax.swing.*;
import java.awt.*;

import static practicas.hebras.Hebras.log;

/**
 * Clase Coche que representa el coche de la montaña rusa.
 * Gestiona la sincronización entre pasajeros y el ciclo de viaje.
 * 
 * Estados del coche:
 * - Entrada abierta: los pasajeros pueden subir
 * - Coche lleno: empieza el viaje
 * - Salida abierta: los pasajeros pueden bajar
 * - Coche vacío: se reinicia el ciclo
 */
public class Coche extends Thread {
    private final PanelEstado panel;
    private final int C; // Capacidad del coche

    // Variables de condición de sincronización
    private boolean pEntradaAbierta = true;   // CS-P1: Puerta de entrada
    private boolean pSalidaAbierta = false;   // CS-P2: Puerta de salida
    private boolean esperoLleno = true;       // CS-C1: Coche espera llenarse
    private boolean esperaVacio = true;       // CS-C2: Coche espera vaciarse

    private int numPas = 0; // Número de pasajeros actuales en el coche

    /**
     * Constructor del coche.
     * @param capacidad Número máximo de pasajeros
     * @param panel Panel de la GUI para actualizaciones visuales
     */
    public Coche(int capacidad, PanelEstado panel) {
        this.C = capacidad;
        this.panel = panel;
        this.setName("Coche");
    }

    /**
     * Método llamado por los pasajeros cuando quieren subir al coche.
     * Gestiona todo el ciclo: espera en cola, subida, viaje y bajada.
     * @param id Identificador del pasajero
     * @throws InterruptedException Si el hilo es interrumpido
     */
    public void nuevoPasajero(int id) throws InterruptedException {
        // El pasajero entra en la cola
        SwingUtilities.invokeLater(() -> panel.pasaACola(id));

        synchronized (this) {
            // Esperar a que la entrada esté abierta (CS-P1)
            while (!pEntradaAbierta) {
                wait();
            }

            // Subir al coche
            numPas++;
            log("Pasajero " + id + " sube al coche. Hay " + numPas + " pasajeros.");
            SwingUtilities.invokeLater(() -> panel.entraCoche(id));

            // Si el coche está lleno, cerrar entrada y notificar al coche
            if (numPas == C) {
                pEntradaAbierta = false;
                esperoLleno = false; // CS-C1: Notificar que está lleno
                notifyAll();
            }

            // Esperar a que termine el viaje y se abra la salida (CS-P2)
            while (!pSalidaAbierta) {
                wait();
            }
        }

        // Bajar del coche (fuera del monitor para permitir bajada paralela)
        Thread.sleep(500); // Pausa simulando la bajada
        SwingUtilities.invokeLater(() -> panel.saleCoche(id));

        synchronized (this) {
            numPas--;
            log("Pasajero " + id + " se baja del coche. Quedan " + numPas + " pasajeros.");

            // Si el coche está vacío, reiniciar el ciclo
            if (numPas == 0) {
                SwingUtilities.invokeLater(() -> panel.setColorCoche(Color.LIGHT_GRAY));
                pEntradaAbierta = true;  // CS-P1: Abrir entrada
                pSalidaAbierta = false;  // CS-P2: Cerrar salida
                esperaVacio = false;     // CS-C2: Notificar que está vacío
                notifyAll();
            }
        }
    }

    /**
     * El coche espera a que se llene de pasajeros.
     * @throws InterruptedException Si el hilo es interrumpido
     */
    public synchronized void esperoLleno() throws InterruptedException {
        // Esperar hasta que el coche esté lleno (CS-C1)
        while (esperoLleno) {
            wait();
        }
        
        System.out.println("\t\tCoche lleno, empieza el viaje");
        SwingUtilities.invokeLater(() -> panel.setColorCoche(Color.GREEN));
        esperoLleno = true; // Reiniciar para el próximo ciclo
    }

    /**
     * Fin del viaje: permite que los pasajeros bajen.
     * @throws InterruptedException Si el hilo es interrumpido
     */
    public synchronized void finViaje() throws InterruptedException {
        // Abrir la puerta de salida y notificar a los pasajeros
        pSalidaAbierta = true; // CS-P2
        notifyAll();
        
        log("\t\tFin del viaje");

        // Esperar a que todos los pasajeros bajen (CS-C2)
        while (esperaVacio) {
            wait();
        }
        esperaVacio = true; // Reiniciar para el próximo ciclo
    }

    /**
     * Ciclo principal del coche:
     * 1. Esperar a llenarse
     * 2. Realizar el viaje
     * 3. Permitir bajada
     * 4. Repetir
     */
    @Override
    public void run() {
        while (true) {
            try {
                // Esperar a que se llene
                esperoLleno();

                // Simular viaje (2 segundos)
                Thread.sleep(2000);

                // Finalizar viaje y permitir bajada
                finViaje();

                // Breve descanso antes del siguiente ciclo
                Thread.sleep(800);

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
