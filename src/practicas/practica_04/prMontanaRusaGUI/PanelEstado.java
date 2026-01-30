package practicas.practica_04.prMontanaRusaGUI;

import javax.swing.*;
import java.awt.*;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Panel principal de la GUI de la Montaña Rusa.
 * Contiene tres subpaneles: Parque, Cola y Coche.
 * Los pasajeros se mueven entre estos paneles según su estado.
 */
public class PanelEstado extends JPanel {
    // Subpaneles para cada área
    private final JPanel panelParque = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 6));
    private final JPanel panelCola = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 6));
    private final JPanel panelCoche = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 6));

    // Map para etiquetas de pasajeros (sincronizado para acceso desde múltiples hilos)
    private final Map<Integer, JLabel> etiquetas = Collections.synchronizedMap(new HashMap<>());

    // Map para saber en qué panel está cada pasajero
    private final Map<Integer, JPanel> pasajerosPanel = Collections.synchronizedMap(new HashMap<>());

    /**
     * Constructor del panel principal.
     * Configura el layout y los bordes de los subpaneles.
     */
    public PanelEstado() {
        this.setLayout(new GridLayout(3, 1));
        
        // Configurar bordes con títulos
        panelParque.setBorder(BorderFactory.createTitledBorder("Parque"));
        panelCola.setBorder(BorderFactory.createTitledBorder("Cola (espera)"));
        panelCoche.setBorder(BorderFactory.createTitledBorder("Coche"));
        
        // Color inicial del coche
        panelCoche.setBackground(Color.LIGHT_GRAY);
        
        // Añadir subpaneles al panel principal
        this.add(panelParque);
        this.add(panelCola);
        this.add(panelCoche);
    }

    /**
     * Crea (si no existe) y devuelve la etiqueta del pasajero.
     * @param id Identificador del pasajero
     * @return JLabel asociado al pasajero
     */
    private JLabel etiquetaDe(int id) {
        if (!etiquetas.containsKey(id)) {
            JLabel etiqueta = new JLabel("P" + id, SwingConstants.CENTER);
            etiqueta.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            etiqueta.setBackground(Color.CYAN);
            etiqueta.setOpaque(true);
            etiqueta.setPreferredSize(new Dimension(40, 40));
            etiquetas.put(id, etiqueta);
        }
        return etiquetas.get(id);
    }

    /**
     * Mueve un pasajero de su panel actual a otro panel.
     * @param id Identificador del pasajero
     * @param panel Panel de destino
     */
    private void mover(int id, JPanel panel) {
        JLabel etiqueta = etiquetaDe(id);
        
        // Si el pasajero ya está en algún panel, quitarlo
        if (pasajerosPanel.containsKey(id)) {
            pasajerosPanel.get(id).remove(etiqueta);
        }
        
        // Añadir al nuevo panel
        panel.add(etiqueta);
        pasajerosPanel.put(id, panel);
        
        // Actualizar la GUI
        revalidate();
        repaint();
    }

    /**
     * El pasajero entra/aparece en el parque (estado inicial o después de bajar).
     * @param id Identificador del pasajero
     */
    public void entraParque(int id) {
        mover(id, panelParque);
    }

    /**
     * El pasajero pasa del parque a la cola (esperando para subir).
     * @param id Identificador del pasajero
     */
    public void pasaACola(int id) {
        mover(id, panelCola);
    }

    /**
     * El pasajero entra/sube al coche.
     * @param id Identificador del pasajero
     */
    public void entraCoche(int id) {
        mover(id, panelCoche);
    }

    /**
     * El pasajero sale/baja del coche y vuelve al parque.
     * @param id Identificador del pasajero
     */
    public void saleCoche(int id) {
        mover(id, panelParque);
    }

    /**
     * Cambia el color del panel del coche.
     * @param color Nuevo color para el panel del coche
     */
    public void setColorCoche(Color color) {
        panelCoche.setBackground(color);
    }
}
