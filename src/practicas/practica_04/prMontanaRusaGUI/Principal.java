package practicas.practica_04.prMontanaRusaGUI;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

import static practicas.hebras.Hebras.thread;

/**
 * Clase principal de la simulación de Montaña Rusa con GUI.
 * 
 * Simula el comportamiento de pasajeros en un parque de atracciones:
 * - Los pasajeros pasean por el parque
 * - Deciden ir a la cola de la montaña rusa
 * - Suben al coche cuando hay espacio
 * - Realizan el viaje cuando el coche está lleno
 * - Bajan y vuelven a pasear
 */
public class Principal {

    /**
     * Inicia el programa creando el coche y los pasajeros.
     * @param panel Panel de la GUI para actualizaciones visuales
     */
    static void iniciarPrograma(PanelEstado panel) {
        int C = 4;        // Capacidad del coche
        int NumPas = 10;  // Número de pasajeros

        // Crear y arrancar el coche
        Coche coche = new Coche(C, panel);
        coche.start();

        Random r = new Random();

        // Crear cada pasajero en su propio hilo
        for (int i = 0; i < NumPas; i++) {
            int finalI = i;

            thread(() -> {
                // Al inicio, el pasajero está en el parque
                SwingUtilities.invokeLater(() -> panel.entraParque(finalI));

                while (true) {
                    try {
                        // Pasear por el parque (tiempo aleatorio)
                        Thread.sleep(1000 + r.nextInt(2500));

                        // Decidir aleatoriamente si ir a la montaña rusa
                        if (r.nextBoolean()) {
                            // Intentar subir al coche
                            coche.nuevoPasajero(finalI);

                            // Después de bajar, descansar un poco antes de volver
                            Thread.sleep(800 + r.nextInt(1500));
                        }
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            });
        }
    }

    /**
     * Crea la interfaz gráfica.
     */
    static void crearGUI() {
        JFrame ventana = new JFrame("Montaña Rusa - Simulación");
        PanelEstado panel = new PanelEstado();
        
        ventana.setContentPane(panel);
        ventana.pack();
        ventana.setMinimumSize(new Dimension(1000, 400));
        ventana.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
        
        // Iniciar la simulación
        iniciarPrograma(panel);
    }

    /**
     * Punto de entrada del programa.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Principal::crearGUI);
    }
}
