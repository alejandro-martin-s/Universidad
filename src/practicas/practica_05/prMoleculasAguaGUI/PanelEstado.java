package practicas.practica_05.prMoleculasAguaGUI;

import javax.swing.*;
import java.awt.*;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Panel principal de la GUI de Moléculas de Agua.
 * Contiene tres subpaneles: Hidrógeno (espera), Oxígeno (espera) y Agua (formadas).
 * Los átomos se mueven entre estos paneles según su estado.
 */
public class PanelEstado extends JPanel {
    // Colores para los diferentes elementos
    private static final Color COLOR_HIDROGENO = new Color(135, 206, 250); // Azul claro
    private static final Color COLOR_OXIGENO = new Color(255, 160, 122);   // Naranja claro
    private static final Color COLOR_MOLECULA = new Color(100, 149, 237);  // Azul agua
    private static final Color COLOR_FONDO_AGUA = new Color(224, 255, 255); // Cian claro
    
    // Subpaneles para cada área
    private final JPanel panelHidrogeno = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 6));
    private final JPanel panelOxigeno = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 6));
    private final JPanel panelAgua = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
    
    // Map para etiquetas de átomos (sincronizado para acceso desde múltiples hilos)
    private final Map<Atomo, JLabel> etiquetas = Collections.synchronizedMap(new HashMap<>());
    
    // Contador de moléculas
    private int contadorMoleculas = 0;
    private final JLabel labelContador;
    
    /**
     * Constructor del panel principal.
     * Configura el layout y los bordes de los subpaneles.
     */
    public PanelEstado() {
        this.setLayout(new BorderLayout());
        
        // Panel central con los 3 subpaneles
        JPanel panelCentral = new JPanel(new GridLayout(3, 1, 5, 5));
        panelCentral.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Configurar bordes con títulos y colores
        panelHidrogeno.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(COLOR_HIDROGENO.darker(), 2),
            "Hidrógenos esperando (H)"));
        panelHidrogeno.setBackground(new Color(240, 248, 255));
        
        panelOxigeno.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(COLOR_OXIGENO.darker(), 2),
            "Oxígenos esperando (O)"));
        panelOxigeno.setBackground(new Color(255, 245, 238));
        
        panelAgua.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(COLOR_MOLECULA.darker(), 2),
            "Moléculas de Agua (H2O)"));
        panelAgua.setBackground(COLOR_FONDO_AGUA);
        
        // Añadir subpaneles
        panelCentral.add(panelHidrogeno);
        panelCentral.add(panelOxigeno);
        panelCentral.add(panelAgua);
        
        this.add(panelCentral, BorderLayout.CENTER);
        
        // Panel inferior con contador
        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        labelContador = new JLabel("Moléculas formadas: 0");
        labelContador.setFont(new Font("Arial", Font.BOLD, 14));
        panelInferior.add(labelContador);
        this.add(panelInferior, BorderLayout.SOUTH);
    }
    
    /**
     * Crea una etiqueta para un átomo.
     * @param atomo El átomo a representar
     * @return JLabel configurado
     */
    private JLabel crearEtiqueta(Atomo atomo) {
        JLabel etiqueta = new JLabel(atomo.toString(), SwingConstants.CENTER);
        etiqueta.setFont(new Font("Arial", Font.BOLD, 14));
        etiqueta.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.DARK_GRAY, 1),
            BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
        
        if (atomo.esHidrogeno()) {
            etiqueta.setBackground(COLOR_HIDROGENO);
        } else {
            etiqueta.setBackground(COLOR_OXIGENO);
        }
        etiqueta.setOpaque(true);
        etiqueta.setPreferredSize(new Dimension(45, 35));
        
        return etiqueta;
    }
    
    /**
     * Obtiene o crea la etiqueta de un átomo.
     * @param atomo El átomo
     * @return JLabel asociado
     */
    private JLabel etiquetaDe(Atomo atomo) {
        if (!etiquetas.containsKey(atomo)) {
            etiquetas.put(atomo, crearEtiqueta(atomo));
        }
        return etiquetas.get(atomo);
    }
    
    /**
     * Añade un átomo de hidrógeno al panel de espera.
     * @param h Átomo de hidrógeno
     */
    public void esperaHidrogeno(Atomo h) {
        JLabel etiqueta = etiquetaDe(h);
        panelHidrogeno.add(etiqueta);
        revalidate();
        repaint();
    }
    
    /**
     * Añade un átomo de oxígeno al panel de espera.
     * @param o Átomo de oxígeno
     */
    public void esperaOxigeno(Atomo o) {
        JLabel etiqueta = etiquetaDe(o);
        panelOxigeno.add(etiqueta);
        revalidate();
        repaint();
    }
    
    /**
     * Forma una molécula de agua con los 3 átomos proporcionados.
     * Quita los átomos de sus paneles de espera y crea un panel de molécula.
     * 
     * @param h1 Primer átomo de hidrógeno
     * @param h2 Segundo átomo de hidrógeno
     * @param o  Átomo de oxígeno
     */
    public void formarMolecula(Atomo h1, Atomo h2, Atomo o) {
        // Obtener las etiquetas
        JLabel labelH1 = etiquetas.get(h1);
        JLabel labelH2 = etiquetas.get(h2);
        JLabel labelO = etiquetas.get(o);
        
        // Quitar de los paneles de espera
        if (labelH1 != null) panelHidrogeno.remove(labelH1);
        if (labelH2 != null) panelHidrogeno.remove(labelH2);
        if (labelO != null) panelOxigeno.remove(labelO);
        
        // Limpiar referencias
        etiquetas.remove(h1);
        etiquetas.remove(h2);
        etiquetas.remove(o);
        
        // Crear panel de molécula
        JPanel molecula = crearPanelMolecula(h1, h2, o);
        panelAgua.add(molecula);
        
        // Actualizar contador
        contadorMoleculas++;
        labelContador.setText("Moléculas formadas: " + contadorMoleculas);
        
        revalidate();
        repaint();
    }
    
    /**
     * Crea un panel visual que representa una molécula de agua.
     * @param h1 Primer hidrógeno
     * @param h2 Segundo hidrógeno
     * @param o Oxígeno
     * @return JPanel con la representación visual de H2O
     */
    private JPanel crearPanelMolecula(Atomo h1, Atomo h2, Atomo o) {
        JPanel molecula = new JPanel(new FlowLayout(FlowLayout.CENTER, 2, 2));
        molecula.setBackground(COLOR_MOLECULA);
        molecula.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COLOR_MOLECULA.darker(), 2),
            BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
        
        // Crear mini-etiquetas para los átomos de la molécula
        JLabel lh1 = crearMiniEtiqueta(h1.toString(), COLOR_HIDROGENO);
        JLabel lh2 = crearMiniEtiqueta(h2.toString(), COLOR_HIDROGENO);
        JLabel lo = crearMiniEtiqueta(o.toString(), COLOR_OXIGENO);
        
        molecula.add(lh1);
        molecula.add(lo);
        molecula.add(lh2);
        
        // Tooltip informativo
        molecula.setToolTipText("Molécula: " + h1 + " + " + o + " + " + h2);
        
        return molecula;
    }
    
    /**
     * Crea una etiqueta pequeña para mostrar dentro de una molécula.
     * @param texto Texto a mostrar
     * @param color Color de fondo
     * @return JLabel configurado
     */
    private JLabel crearMiniEtiqueta(String texto, Color color) {
        JLabel label = new JLabel(texto, SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 11));
        label.setBackground(color);
        label.setOpaque(true);
        label.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
        label.setPreferredSize(new Dimension(30, 25));
        return label;
    }
    
    /**
     * Limpia todos los paneles para reiniciar la simulación.
     */
    public void limpiar() {
        panelHidrogeno.removeAll();
        panelOxigeno.removeAll();
        panelAgua.removeAll();
        etiquetas.clear();
        contadorMoleculas = 0;
        labelContador.setText("Moléculas formadas: 0");
        revalidate();
        repaint();
    }
}
