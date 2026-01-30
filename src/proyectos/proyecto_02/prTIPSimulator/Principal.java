package proyectos.proyecto_02.prTIPSimulator;

import javax.swing.*;
import java.awt.*;

/**
 * Clase Principal del simulador TIP (Tree Identify Protocol).
 * 
 * El protocolo TIP es parte del estándar IEEE 1394 (FireWire) y se utiliza
 * para establecer un líder/raíz en una red de nodos conectados.
 * 
 * Este simulador permite visualizar el intercambio de mensajes entre nodos
 * y cómo se resuelve la elección del líder.
 */
public class Principal {

    /**
     * Crea la interfaz gráfica del simulador con configuración específica.
     * @param titulo Título de la ventana
     * @param N Número de nodos
     * @param configuracion Configuración a utilizar
     */
    static void crearGUI(String titulo, int N, Configuracion configuracion) {
        JFrame ventana = new JFrame(titulo);
        
        // Crear panel con configuración especificada
        Panel panel = new Panel(N, configuracion);
        
        ventana.setContentPane(panel);
        ventana.setMinimumSize(new Dimension(40, 40));
        ventana.pack();
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
        ventana.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    }

    /**
     * Punto de entrada del programa.
     * Usa la configuración 5 con 7 nodos por defecto (como la profesora).
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> crearGUI("Protocolo TIP", 7, panel -> CrearNodos.configuracion5(panel)));
    }
}
