package REPASO_EXAMEN;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║  TEMA 6: INTERFACES GRÁFICAS CON SWING                                   ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║  Conceptos: JFrame, JPanel, JLabel, JButton, JCheckBox, JTextArea,        ║
 * ║  Layouts, Timer, SwingUtilities.invokeLater, bordes, colores              ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║  Fuente: PanelEstado (Montaña Rusa, Moléculas), Panel (TIP, ConcurLab),   ║
 * ║  Panel (Papá Noel)                                                        ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */

import javax.swing.*;
import java.awt.*;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class T6_GUI_Swing {

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ SECCIÓN 1: ESTRUCTURA BÁSICA DE PROGRAMA CON GUI                      ║
    // ║ MEMORIZAR ESTE PATRÓN - Sale en TODOS los ejercicios                  ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    /*
     * PATRÓN OBLIGATORIO:
     * 
     *   public static void main(String[] args) {
     *       SwingUtilities.invokeLater(() -> crearGUI());
     *   }
     * 
     * ¿Por qué invokeLater? → La GUI de Swing SOLO se puede tocar
     * desde el "Event Dispatch Thread" (EDT). invokeLater asegura eso.
     * 
     * ESTRUCTURA TÍPICA:
     * 
     *   static void crearGUI() {
     *       JFrame ventana = new JFrame("Título");
     *       MiPanel panel = new MiPanel();
     *       ventana.setContentPane(panel);
     *       ventana.pack();                    // Ajustar tamaño
     *       ventana.setMinimumSize(new Dimension(800, 400));
     *       ventana.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
     *       ventana.setLocationRelativeTo(null); // Centrar en pantalla
     *       ventana.setVisible(true);
     *       // Iniciar lógica DESPUÉS de mostrar ventana
     *       iniciarPrograma(panel);
     *   }
     */

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ SECCIÓN 2: LAYOUTS - Cómo organizar componentes                       ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    /*
     * ┌──────────────────────────────────────────────────────────────────┐
     * │ LAYOUTS MÁS USADOS:                                             │
     * ├──────────────────────────────────────────────────────────────────┤
     * │                                                                  │
     * │ BorderLayout (por defecto en JFrame):                            │
     * │   ┌───────NORTH────────┐                                        │
     * │   │WEST│ CENTER  │EAST│                                         │
     * │   └───────SOUTH────────┘                                        │
     * │   panel.add(comp, BorderLayout.NORTH);                          │
     * │                                                                  │
     * │ GridLayout(filas, cols):                                         │
     * │   ┌──┬──┬──┐                                                    │
     * │   │  │  │  │  Todas las celdas del MISMO tamaño                 │
     * │   ├──┼──┼──┤                                                    │
     * │   │  │  │  │  new GridLayout(2, 3)                              │
     * │   └──┴──┴──┘                                                    │
     * │                                                                  │
     * │ FlowLayout(alineación, hgap, vgap):                             │
     * │   [comp1] [comp2] [comp3]  → En fila, se envuelven              │
     * │   new FlowLayout(FlowLayout.LEFT, 6, 6)                        │
     * │                                                                  │
     * └──────────────────────────────────────────────────────────────────┘
     */

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ SECCIÓN 3: PANEL CON 3 SUBPANELES (Patrón más frecuente)             ║
    // ║ (Patrón: Montaña Rusa, Moléculas de Agua, Papá Noel)                 ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    /**
     * Panel con ZONAS para mostrar elementos que se mueven entre ellas.
     * 
     * PATRÓN REPETIDO:
     * 1. Crear subpaneles con FlowLayout
     * 2. Crear JLabels para representar elementos
     * 3. Map<id, JLabel> para encontrar etiquetas rápido
     * 4. Map<id, JPanel> para saber en qué panel está cada una
     * 5. Métodos mover(): quitar de un panel, añadir a otro
     * 6. Llamar revalidate() + repaint() después de mover
     */
    static class PanelEstado extends JPanel {

        // Subpaneles (zonas visuales)
        private final JPanel panelZona1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 6));
        private final JPanel panelZona2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 6));
        private final JPanel panelZona3 = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 6));

        // Mapas para gestionar componentes
        private final Map<Integer, JLabel> etiquetas =
            Collections.synchronizedMap(new HashMap<>()); // ← Thread-safe
        private final Map<Integer, JPanel> ubicacion =
            Collections.synchronizedMap(new HashMap<>());

        public PanelEstado() {
            // Layout principal: 3 zonas apiladas verticalmente
            this.setLayout(new GridLayout(3, 1));

            // Bordes con título (SIEMPRE en exámenes)
            panelZona1.setBorder(BorderFactory.createTitledBorder("Zona 1 - Parque"));
            panelZona2.setBorder(BorderFactory.createTitledBorder("Zona 2 - Cola"));
            panelZona3.setBorder(BorderFactory.createTitledBorder("Zona 3 - Coche"));

            // Color de fondo del panel 3 (cambiable)
            panelZona3.setBackground(Color.LIGHT_GRAY);

            this.add(panelZona1);
            this.add(panelZona2);
            this.add(panelZona3);
        }

        /**
         * Crear o recuperar la etiqueta de un elemento.
         */
        private JLabel etiquetaDe(int id) {
            if (!etiquetas.containsKey(id)) {
                JLabel label = new JLabel("P" + id, SwingConstants.CENTER);
                label.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                label.setBackground(Color.CYAN);
                label.setOpaque(true);  // ← ¡OBLIGATORIO para ver el color de fondo!
                label.setPreferredSize(new Dimension(40, 40));
                etiquetas.put(id, label);
            }
            return etiquetas.get(id);
        }

        /**
         * MÉTODO GENÉRICO PARA MOVER ETIQUETA ENTRE PANELES.
         * 
         * 1. Obtener la etiqueta
         * 2. Quitar del panel actual
         * 3. Añadir al nuevo panel
         * 4. revalidate() + repaint() → ¡OBLIGATORIO para que se vea!
         */
        private void mover(int id, JPanel destino) {
            JLabel etiqueta = etiquetaDe(id);

            // Quitar del panel actual (si estaba en alguno)
            if (ubicacion.containsKey(id)) {
                ubicacion.get(id).remove(etiqueta);
            }

            // Añadir al nuevo panel
            destino.add(etiqueta);
            ubicacion.put(id, destino);

            // ¡OBLIGATORIO! Sin esto no se ve el cambio
            revalidate();
            repaint();
        }

        // Métodos públicos para mover elementos
        public void entraZona1(int id)  { mover(id, panelZona1); }
        public void pasaAZona2(int id)  { mover(id, panelZona2); }
        public void entraZona3(int id)  { mover(id, panelZona3); }
        public void saleDeZona3(int id) { mover(id, panelZona1); } // Vuelve a zona 1

        /**
         * Cambiar color de fondo de una zona.
         * (Ejemplo: verde cuando el coche viaja, gris cuando está parado)
         */
        public void setColorZona3(Color color) {
            panelZona3.setBackground(color);
        }
    }

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ SECCIÓN 4: LLAMAR A LA GUI DESDE OTRAS HEBRAS                        ║
    // ║ SwingUtilities.invokeLater() - ¡OBLIGATORIO!                         ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    /*
     * ╔══════════════════════════════════════════════════════════════╗
     * ║ REGLA ABSOLUTA:                                             ║
     * ║ La GUI solo se toca desde el EDT (Event Dispatch Thread).   ║
     * ║                                                              ║
     * ║ Desde CUALQUIER otra hebra:                                  ║
     * ║                                                              ║
     * ║   SwingUtilities.invokeLater(() -> {                         ║
     * ║       panel.moverElemento(id);                               ║
     * ║   });                                                        ║
     * ║                                                              ║
     * ║ NUNCA hacer directamente:                                    ║
     * ║   panel.moverElemento(id);  // ← ¡ERROR! Si estás en otra   ║
     * ║                             //   hebra distinta del EDT      ║
     * ╚══════════════════════════════════════════════════════════════╝
     * 
     * EJEMPLO CORRECTO (de la Montaña Rusa):
     * 
     *   public void nuevoPasajero(int id) throws InterruptedException {
     *       // Desde la hebra del pasajero → invokeLater
     *       SwingUtilities.invokeLater(() -> panel.pasaACola(id));
     *       
     *       synchronized (this) {
     *           while (!pEntradaAbierta) { wait(); }
     *           numPas++;
     *           SwingUtilities.invokeLater(() -> panel.entraCoche(id));
     *           // ... etc
     *       }
     *   }
     */

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ SECCIÓN 5: javax.swing.Timer (Actualización periódica)                ║
    // ║ (Patrón: ConcurLab - cuadrícula con animación)                       ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    /**
     * TIMER DE SWING:
     * - Ejecuta una acción periódicamente EN EL EDT (thread-safe)
     * - NO confundir con java.util.Timer
     * 
     * Timer timer = new Timer(300, e -> actualiza()); // Cada 300ms
     * timer.start();
     * timer.stop();
     * timer.setDelay(nuevoDlay);
     */
    static class PanelConTimer extends JPanel {
        private final JLabel[][] cuadro;
        private final int N;
        private Timer timer;
        private int delay = 300;
        private Random random = new Random();
        private int filaResaltada = -1, colResaltada = -1;

        // Para modo secuencial
        private int nextFila = 0, nextCol = 0;
        private JCheckBox chkSecuencial;

        public PanelConTimer(int N) {
            this.N = N;
            this.cuadro = new JLabel[N][N];
            this.setLayout(new BorderLayout());

            // ═══ PANEL NORTE: Controles ═══
            JPanel norte = new JPanel(new FlowLayout());
            chkSecuencial = new JCheckBox("Modo secuencia");
            JButton btnReiniciar = new JButton("Reiniciar");
            btnReiniciar.addActionListener(e -> reiniciar());
            norte.add(chkSecuencial);
            norte.add(btnReiniciar);
            this.add(norte, BorderLayout.NORTH);

            // ═══ PANEL CENTRO: Cuadrícula ═══
            JPanel centro = new JPanel(new GridLayout(N, N, 2, 2));
            for (int i = 0; i < N; i++) {
                for (int j = 0; j < N; j++) {
                    cuadro[i][j] = new JLabel("0", SwingConstants.CENTER);
                    cuadro[i][j].setOpaque(true); // ← ¡Para ver color de fondo!
                    cuadro[i][j].setBackground(Color.LIGHT_GRAY);
                    cuadro[i][j].setBorder(BorderFactory.createLineBorder(Color.WHITE));
                    cuadro[i][j].setFont(new Font("Arial", Font.BOLD, 14));
                    centro.add(cuadro[i][j]);
                }
            }
            this.add(centro, BorderLayout.CENTER);

            // ═══ PANEL SUR: Control de velocidad ═══
            JPanel sur = new JPanel(new FlowLayout());
            JLabel lblVelocidad = new JLabel("Velocidad: " + delay + "ms");
            JButton btnLento = new JButton("- Más Lento");
            JButton btnRapido = new JButton("+ Más Rápido");

            btnLento.addActionListener(e -> {
                delay = Math.min(2000, delay + 50);
                timer.setDelay(delay);
                lblVelocidad.setText("Velocidad: " + delay + "ms");
            });
            btnRapido.addActionListener(e -> {
                delay = Math.max(50, delay - 50);
                timer.setDelay(delay);
                lblVelocidad.setText("Velocidad: " + delay + "ms");
            });

            sur.add(btnLento);
            sur.add(lblVelocidad);
            sur.add(btnRapido);
            this.add(sur, BorderLayout.SOUTH);

            // ═══ TIMER: Actualización periódica ═══
            timer = new Timer(delay, e -> actualiza());
            reiniciar();
            timer.start();
        }

        private void reiniciar() {
            nextFila = 0; nextCol = 0;
            for (int i = 0; i < N; i++)
                for (int j = 0; j < N; j++) {
                    cuadro[i][j].setText(String.valueOf(random.nextInt(1000)));
                    cuadro[i][j].setBackground(Color.LIGHT_GRAY);
                }
        }

        private void actualiza() {
            // Limpiar celda anterior
            if (filaResaltada >= 0)
                cuadro[filaResaltada][colResaltada].setBackground(Color.LIGHT_GRAY);

            if (chkSecuencial.isSelected()) {
                filaResaltada = nextFila;
                colResaltada = nextCol;
                nextCol++;
                if (nextCol >= N) { nextCol = 0; nextFila = (nextFila + 1) % N; }
            } else {
                filaResaltada = random.nextInt(N);
                colResaltada = random.nextInt(N);
            }

            // Resaltar nueva celda e incrementar valor
            cuadro[filaResaltada][colResaltada].setBackground(Color.YELLOW);
            int valor = Integer.parseInt(cuadro[filaResaltada][colResaltada].getText());
            cuadro[filaResaltada][colResaltada].setText(String.valueOf((valor + 1) % 1000));
        }
    }

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ SECCIÓN 6: PANEL CON ÁREAS DE TEXTO (Patrón: TIP, Papá Noel)        ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    static class PanelConLogs extends JPanel {
        private final JTextArea[] areas;
        private final JButton btnIniciar = new JButton("Iniciar");

        public PanelConLogs(int numAreas) {
            this.areas = new JTextArea[numAreas];
            this.setLayout(new BorderLayout());

            JPanel panelNodos = new JPanel(new GridLayout(1, numAreas, 10, 10));
            panelNodos.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

            for (int i = 0; i < numAreas; i++) {
                JPanel panelNodo = new JPanel(new BorderLayout());
                panelNodo.setBorder(BorderFactory.createTitledBorder("Nodo " + i));

                areas[i] = new JTextArea(15, 20);
                areas[i].setEditable(false);
                areas[i].setFont(new Font("Monospaced", Font.PLAIN, 11));

                JScrollPane scroll = new JScrollPane(areas[i]);
                scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

                panelNodo.add(scroll, BorderLayout.CENTER);
                panelNodos.add(panelNodo);
            }

            this.add(panelNodos, BorderLayout.CENTER);

            JPanel panelBoton = new JPanel(new FlowLayout());
            btnIniciar.setFont(new Font("Arial", Font.BOLD, 14));
            panelBoton.add(btnIniciar);
            this.add(panelBoton, BorderLayout.SOUTH);
        }

        /**
         * Escribir en un área desde cualquier hebra.
         * USA invokeLater SIEMPRE.
         */
        public void escribe(int nodo, String texto) {
            SwingUtilities.invokeLater(() -> {
                areas[nodo].append(texto + "\n");
                // Auto-scroll al final
                areas[nodo].setCaretPosition(areas[nodo].getDocument().getLength());
            });
        }

        /**
         * Cambiar color de fondo de un nodo (ej: verde = líder, rosa = perdedor).
         */
        public void setColorNodo(int nodo, Color color) {
            SwingUtilities.invokeLater(() -> areas[nodo].setBackground(color));
        }
    }

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ SECCIÓN 7: PANEL CON Consumer<T> PARA REINICIO                       ║
    // ║ (Patrón: Moléculas de Agua con botón Reiniciar)                      ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    /*
     * PATRÓN: Usar Consumer<Panel> para desacoplar la creación de la GUI
     *         de la lógica de inicialización.
     * 
     *   static void crearGUI(Consumer<MiPanel> inicializador) {
     *       JFrame ventana = new JFrame("Título");
     *       MiPanel panel = new MiPanel();
     *       ventana.setContentPane(panel);
     *       // ...
     *       
     *       JButton btnReiniciar = new JButton("Reiniciar");
     *       btnReiniciar.addActionListener(e -> inicializador.accept(panel));
     *       
     *       inicializador.accept(panel); // Primera ejecución
     *   }
     * 
     *   // En main:
     *   SwingUtilities.invokeLater(() -> crearGUI(panel -> iniciarPrograma(panel)));
     *   // O con referencia a método:
     *   SwingUtilities.invokeLater(() -> crearGUI(Principal::iniciarPrograma));
     */

    /*
     * ╔════════════════════════════════════════════════════════════════════════╗
     * ║ RESUMEN: CHEATSHEET DE SWING                                         ║
     * ╠════════════════════════════════════════════════════════════════════════╣
     * ║                                                                       ║
     * ║ COMPONENTES:                                                          ║
     * ║   JFrame          → Ventana principal                                 ║
     * ║   JPanel          → Contenedor de componentes                         ║
     * ║   JLabel          → Texto/icono estático                              ║
     * ║   JButton         → Botón clickeable                                  ║
     * ║   JCheckBox       → Casilla de verificación                           ║
     * ║   JTextArea       → Área de texto multilinea                          ║
     * ║   JScrollPane     → Scroll para un componente                         ║
     * ║                                                                       ║
     * ║ CONFIGURACIONES IMPORTANTES:                                          ║
     * ║   label.setOpaque(true)           → Ver color de fondo                ║
     * ║   label.setBackground(Color.X)    → Color de fondo                    ║
     * ║   comp.setBorder(...)             → Borde                             ║
     * ║   comp.setPreferredSize(Dimension) → Tamaño preferido                 ║
     * ║   comp.setFont(new Font("Arial", Font.BOLD, 14))                     ║
     * ║                                                                       ║
     * ║ BORDES:                                                               ║
     * ║   BorderFactory.createTitledBorder("Título")                          ║
     * ║   BorderFactory.createLineBorder(Color.BLACK)                         ║
     * ║   BorderFactory.createEmptyBorder(10,10,10,10)                        ║
     * ║   BorderFactory.createEtchedBorder()                                  ║
     * ║                                                                       ║
     * ║ ACCIONES:                                                             ║
     * ║   button.addActionListener(e -> acción())                             ║
     * ║   checkbox.isSelected()           → boolean                           ║
     * ║   button.setEnabled(false/true)   → Deshabilitar/habilitar            ║
     * ║                                                                       ║
     * ║ DESPUÉS DE MOVER COMPONENTES:                                         ║
     * ║   revalidate();  // Recalcular layout                                 ║
     * ║   repaint();     // Redibujar                                         ║
     * ║                                                                       ║
     * ║ THREAD SAFETY:                                                        ║
     * ║   SwingUtilities.invokeLater(() -> panel.actualizar());               ║
     * ║   Timer timer = new Timer(ms, e -> acción()); // Ya en EDT            ║
     * ╚════════════════════════════════════════════════════════════════════════╝
     */

    // ═══════════════════════════════════════════════════════════════════════
    // MAIN
    // ═══════════════════════════════════════════════════════════════════════

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║  TEMA 6: GUI SWING - Ejecutar para ver interfaces   ║");
        System.out.println("╚══════════════════════════════════════════════════════╝\n");

        // Elegir cuál GUI mostrar (descomentar la que quieras ver):

        // DEMO 1: Panel con 3 zonas y elementos que se mueven
        SwingUtilities.invokeLater(() -> {
            JFrame ventana = new JFrame("Demo: Panel con Zonas");
            PanelEstado panel = new PanelEstado();
            ventana.setContentPane(panel);

            // Simular movimiento de elementos
            for (int i = 0; i < 8; i++) panel.entraZona1(i);

            ventana.pack();
            ventana.setMinimumSize(new Dimension(600, 400));
            ventana.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);

            // Mover elementos con retardo (simulando concurrencia)
            new Thread(() -> {
                try {
                    for (int i = 0; i < 8; i++) {
                        Thread.sleep(800);
                        int id = i;
                        SwingUtilities.invokeLater(() -> panel.pasaAZona2(id));
                    }
                    for (int i = 0; i < 4; i++) {
                        Thread.sleep(400);
                        int id = i;
                        SwingUtilities.invokeLater(() -> panel.entraZona3(id));
                    }
                    Thread.sleep(2000);
                    SwingUtilities.invokeLater(() -> panel.setColorZona3(Color.GREEN));
                    Thread.sleep(2000);
                    for (int i = 0; i < 4; i++) {
                        Thread.sleep(300);
                        int id = i;
                        SwingUtilities.invokeLater(() -> panel.saleDeZona3(id));
                    }
                    SwingUtilities.invokeLater(() -> panel.setColorZona3(Color.LIGHT_GRAY));
                } catch (InterruptedException e) { e.printStackTrace(); }
            }).start();
        });

        // DEMO 2: Panel con Timer (descomentar si quieres verlo)
        // SwingUtilities.invokeLater(() -> {
        //     JFrame v2 = new JFrame("Demo: Timer");
        //     v2.setContentPane(new PanelConTimer(6));
        //     v2.pack();
        //     v2.setMinimumSize(new Dimension(500, 500));
        //     v2.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        //     v2.setLocationRelativeTo(null);
        //     v2.setVisible(true);
        // });
    }
}
