package practicas.practica_05.prMoleculasAguaGUI;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;

import static practicas.hebras.Hebras.thread;

/**
 * Clase principal de la simulación de Moléculas de Agua con GUI.
 * 
 * Simula la formación de moléculas H2O mediante sincronización de átomos:
 * - Los átomos de hidrógeno (H) y oxígeno (O) aparecen aleatoriamente
 * - Cada átomo intenta combinarse llamando a hListo() o oListo()
 * - Cuando hay 2H y 1O disponibles, se forma una molécula
 * - La GUI muestra los átomos esperando y las moléculas formadas
 * 
 * Incluye botón de reinicio para ejecutar de nuevo la simulación.
 */
public class Principal {
    
    // Configuración por defecto
    private static final int NUM_HIDROGENOS = 10;
    private static final int NUM_OXIGENOS = 5;
    
    // Lista de hilos para poder detenerlos al reiniciar
    private static final List<Thread> hilosActivos = new ArrayList<>();
    private static volatile boolean ejecutando = false;
    
    /**
     * Inicia el programa creando el gestor y los átomos.
     * @param panel Panel de la GUI para actualizaciones visuales
     */
    static void iniciarPrograma(PanelEstado panel) {
        // Detener simulación anterior si existe
        detenerSimulacion();
        
        // Limpiar la GUI
        SwingUtilities.invokeLater(panel::limpiar);
        
        ejecutando = true;
        
        // Crear el gestor de agua
        GestorAgua gestor = new GestorAgua(panel);
        
        Random random = new Random();
        
        // Crear átomos de hidrógeno
        for (int i = 0; i < NUM_HIDROGENOS; i++) {
            final Atomo hidrogeno = new Atomo(i, Elemento.HIDROGENO);
            
            Thread t = thread(() -> {
                try {
                    // Espera aleatoria antes de intentar combinarse
                    Thread.sleep(500 + random.nextInt(2000));
                    
                    if (ejecutando) {
                        gestor.hListo(hidrogeno);
                    }
                } catch (InterruptedException e) {
                    // Hilo interrumpido (reinicio)
                    Thread.currentThread().interrupt();
                }
            });
            hilosActivos.add(t);
        }
        
        // Crear átomos de oxígeno
        for (int i = 0; i < NUM_OXIGENOS; i++) {
            final Atomo oxigeno = new Atomo(i, Elemento.OXIGENO);
            
            Thread t = thread(() -> {
                try {
                    // Espera aleatoria antes de intentar combinarse
                    Thread.sleep(800 + random.nextInt(2500));
                    
                    if (ejecutando) {
                        gestor.oListo(oxigeno);
                    }
                } catch (InterruptedException e) {
                    // Hilo interrumpido (reinicio)
                    Thread.currentThread().interrupt();
                }
            });
            hilosActivos.add(t);
        }
    }
    
    /**
     * Detiene todos los hilos de la simulación actual.
     */
    private static void detenerSimulacion() {
        ejecutando = false;
        
        // Interrumpir todos los hilos activos
        for (Thread t : hilosActivos) {
            if (t.isAlive()) {
                t.interrupt();
            }
        }
        hilosActivos.clear();
        
        // Pequeña pausa para asegurar que los hilos se detengan
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    /**
     * Crea la interfaz gráfica utilizando una interfaz funcional.
     * @param inicializador Consumer que recibe el panel y configura la simulación
     */
    static void crearGUI(Consumer<PanelEstado> inicializador) {
        JFrame ventana = new JFrame("Moléculas de Agua H₂O - Simulación");
        ventana.setLayout(new BorderLayout());
        
        // Panel principal de estado
        PanelEstado panel = new PanelEstado();
        ventana.add(panel, BorderLayout.CENTER);
        
        // Panel superior con controles
        JPanel panelControles = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        panelControles.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        
        // Botón de reinicio
        JButton btnReiniciar = new JButton("🔄 Reiniciar Simulación");
        btnReiniciar.setFont(new Font("Arial", Font.BOLD, 14));
        btnReiniciar.setBackground(new Color(100, 149, 237));
        btnReiniciar.setForeground(Color.WHITE);
        btnReiniciar.setFocusPainted(false);
        btnReiniciar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btnReiniciar.addActionListener(e -> {
            System.out.println("\n========== REINICIANDO SIMULACIÓN ==========\n");
            inicializador.accept(panel);
        });
        
        // Información
        JLabel labelInfo = new JLabel("H: " + NUM_HIDROGENOS + " átomos | O: " + NUM_OXIGENOS + " átomos");
        labelInfo.setFont(new Font("Arial", Font.PLAIN, 12));
        
        panelControles.add(labelInfo);
        panelControles.add(btnReiniciar);
        
        ventana.add(panelControles, BorderLayout.NORTH);
        
        // Configuración de la ventana
        ventana.pack();
        ventana.setMinimumSize(new Dimension(800, 500));
        ventana.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
        
        // Iniciar la simulación por primera vez
        inicializador.accept(panel);
    }
    
    /**
     * Punto de entrada del programa.
     */
    public static void main(String[] args) {
        System.out.println("================================================================================");
        System.out.println("        SIMULACIÓN DE FORMACIÓN DE MOLÉCULAS DE AGUA (H₂O)");
        System.out.println("================================================================================");
        System.out.println("Configuración: " + NUM_HIDROGENOS + " Hidrógenos, " + NUM_OXIGENOS + " Oxígenos");
        System.out.println("Moléculas posibles: " + Math.min(NUM_HIDROGENOS / 2, NUM_OXIGENOS));
        System.out.println("================================================================================\n");
        
        // Usar interfaz funcional para parametrizar la creación de la GUI
        SwingUtilities.invokeLater(() -> crearGUI(Principal::iniciarPrograma));
    }
}
