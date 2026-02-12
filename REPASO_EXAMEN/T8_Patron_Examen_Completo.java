/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║  TEMA 8: PATRÓN COMPLETO DE EXAMEN                                        ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║  Ejemplo que integra TODOS los temas:                                     ║
 * ║  Monitor + Hebras + GUI + SwingUtilities.invokeLater                      ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║  Escenario: "Fábrica de Juguetes" (estilo Papá Noel / Montaña Rusa)      ║
 * ║  - N elfos fabrican juguetes (Producer)                                   ║
 * ║  - Cuando hay K juguetes, Papá Noel los recoge (Barrier)                  ║
 * ║  - GUI muestra elfos trabajando, pila de juguetes, y Noel recogiendo     ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 * 
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║  ESTRUCTURA DEL EXAMEN TÍPICO:                                            ║
 * ║                                                                            ║
 * ║  1. MONITOR (recurso compartido)     → clase con synchronized/wait/notify ║
 * ║  2. HEBRAS  (actores del problema)   → implements Runnable                ║
 * ║  3. PANEL   (GUI si lo piden)        → extends JPanel                     ║
 * ║  4. PRINCIPAL (main + crearGUI)      → SwingUtilities.invokeLater        ║
 * ║                                                                            ║
 * ║  En este archivo se muestra el patrón COMPLETO con los 4 elementos.       ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */

package REPASO_EXAMEN;

import javax.swing.*;
import java.awt.*;
import java.util.*;

public class T8_Patron_Examen_Completo {

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ PASO 1: EL MONITOR (Recurso compartido sincronizado)                  ║
    // ║ Esta es la clase MÁS IMPORTANTE del examen.                           ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    /**
     * Monitor: FabricaJuguetes
     * 
     * Controla:
     * - Elfos que fabrican juguetes (uno a la vez en el taller)
     * - Pila de juguetes que se va llenando
     * - Papá Noel espera a que haya K juguetes para recogerlos
     * 
     * REGLAS DE SINCRONIZACIÓN:
     * 1. Solo 1 elfo puede estar fabricando a la vez (acceso exclusivo al taller)
     * 2. Cuando hay K juguetes, Noel los recoge TODOS
     * 3. Los elfos NO pueden fabricar mientras Noel recoge
     *
     * TÉCNICA: 
     * - while(condición) { wait(); } → SIEMPRE while, NUNCA if
     * - notifyAll() → SIEMPRE notifyAll, NUNCA notify (más seguro)
     */
    static class FabricaJuguetes {
        private final int K;                   // Capacidad lote
        private int juguetesListos = 0;        // Juguetes fabricados
        private boolean tallerOcupado = false;  // Un elfo a la vez
        private boolean noelRecogiendo = false; // Noel bloquea el taller
        private final PanelFabrica panel;       // Referencia a la GUI (puede ser null)

        public FabricaJuguetes(int K, PanelFabrica panel) {
            this.K = K;
            this.panel = panel;
        }

        /**
         * ELFO QUIERE FABRICAR:
         * 1. Esperar si el taller está ocupado o Noel está recogiendo
         * 2. Entrar al taller (marcar ocupado)
         * 3. Fabricar (fuera del synchronized → ¡IMPORTANTE!)
         * 4. Salir del taller (marcar libre, incrementar contador)
         * 5. Si hay K juguetes → despertar a Noel
         */
        public synchronized void entrarTaller(int idElfo) throws InterruptedException {
            // ═══ FASE 1: ESPERAR turno ═══
            // PATRÓN: while + wait (NUNCA usar if)
            while (tallerOcupado || noelRecogiendo) {
                wait();
            }
            tallerOcupado = true;

            // Actualizar GUI → invokeLater porque estamos en hebra del elfo
            if (panel != null) {
                SwingUtilities.invokeLater(() -> panel.elfoEntraTaller(idElfo));
            }
        }

        public synchronized void salirTaller(int idElfo) {
            // ═══ FASE 2: TERMINAR fabricación ═══
            tallerOcupado = false;
            juguetesListos++;

            if (panel != null) {
                SwingUtilities.invokeLater(() -> panel.elfoSaleTaller(idElfo, juguetesListos));
            }

            // Si completamos un lote → despertar a todos (incluido Noel)
            notifyAll(); // ← SIEMPRE notifyAll
        }

        /**
         * NOEL QUIERE RECOGER JUGUETES:
         * 1. Esperar a que haya K juguetes
         * 2. Bloquear el taller (noelRecogiendo = true)
         * 3. Recoger (fuera del synchronized)
         * 4. Resetear contador y desbloquear
         */
        public synchronized void esperarLote() throws InterruptedException {
            // Esperar a que se completen K juguetes
            while (juguetesListos < K) {
                wait();
            }
            // Bloquear taller para que no entren más elfos
            noelRecogiendo = true;

            if (panel != null) {
                SwingUtilities.invokeLater(() -> panel.noelRecoge());
            }
        }

        public synchronized void terminarRecogida() {
            juguetesListos = 0;
            noelRecogiendo = false;

            if (panel != null) {
                SwingUtilities.invokeLater(() -> panel.noelTermina());
            }

            // Despertar elfos que estaban esperando
            notifyAll();
        }
    }

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ PASO 2: LAS HEBRAS (Actores del problema)                             ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    /**
     * Hebra Elfo: Fabrica juguetes en bucle infinito.
     * 
     * PATRÓN de hebra:
     * 1. implements Runnable
     * 2. Recibe el monitor en el constructor
     * 3. run() tiene while(true) o for con iteraciones
     * 4. Llama a métodos del monitor
     * 5. Tiene sleep() para simular tiempo de trabajo
     */
    static class Elfo implements Runnable {
        private final int id;
        private final FabricaJuguetes fabrica;

        public Elfo(int id, FabricaJuguetes fabrica) {
            this.id = id;
            this.fabrica = fabrica;
        }

        @Override
        public void run() {
            try {
                while (true) {
                    // 1. Pasear (fuera del monitor → NO sincronizado)
                    Thread.sleep((long)(Math.random() * 2000 + 500));

                    // 2. Entrar al taller (wait si está ocupado)
                    fabrica.entrarTaller(id);

                    // 3. Fabricar juguete (fuera del synchronized → ¡CLAVE!)
                    //    Aquí NO estamos dentro del monitor, así que otros
                    //    elfos que terminan pueden pasar por salirTaller()
                    Thread.sleep((long)(Math.random() * 1500 + 500));

                    // 4. Salir del taller (notifyAll)
                    fabrica.salirTaller(id);
                }
            } catch (InterruptedException e) {
                System.out.println("Elfo " + id + " interrumpido");
            }
        }
    }

    /**
     * Hebra PapáNoel: Espera lotes de K juguetes y los recoge.
     */
    static class PapaNoel implements Runnable {
        private final FabricaJuguetes fabrica;

        public PapaNoel(FabricaJuguetes fabrica) {
            this.fabrica = fabrica;
        }

        @Override
        public void run() {
            try {
                while (true) {
                    // 1. Esperar a que haya K juguetes
                    fabrica.esperarLote();

                    // 2. Recoger juguetes (fuera del monitor)
                    System.out.println("🎅 Papá Noel recoge el lote de juguetes");
                    Thread.sleep(3000); // Simular tiempo de recogida

                    // 3. Terminar recogida (liberar taller)
                    fabrica.terminarRecogida();
                }
            } catch (InterruptedException e) {
                System.out.println("Papá Noel interrumpido");
            }
        }
    }

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ PASO 3: EL PANEL (GUI del problema)                                   ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    /**
     * Panel que muestra el estado de la fábrica.
     * 
     * ESTRUCTURA TÍPICA DE PANEL DE EXAMEN:
     * 1. extends JPanel
     * 2. Layout con subpaneles (GridLayout para zonas, FlowLayout para elementos)
     * 3. Map<id, JLabel> para las etiquetas
     * 4. Métodos públicos para actualizar la GUI
     * 5. Todos los métodos se DEBEN llamar desde EDT (invokeLater)
     */
    static class PanelFabrica extends JPanel {

        // Zonas
        private final JPanel panelDescanso;
        private final JPanel panelTaller;
        private final JPanel panelAlmacen;
        private final JPanel panelNoel;

        // Componentes
        private final Map<Integer, JLabel> elfosLabels = new HashMap<>();
        private final JLabel lblContador;
        private final JLabel lblEstadoNoel;

        public PanelFabrica(int numElfos) {
            this.setLayout(new GridLayout(2, 2, 10, 10));
            this.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

            // ═══ Panel 1: Zona de descanso ═══
            panelDescanso = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 6));
            panelDescanso.setBorder(BorderFactory.createTitledBorder("Descanso"));
            panelDescanso.setBackground(new Color(200, 230, 255));

            // Crear etiquetas para cada elfo
            for (int i = 0; i < numElfos; i++) {
                JLabel lbl = new JLabel("E" + i, SwingConstants.CENTER);
                lbl.setOpaque(true);
                lbl.setBackground(Color.GREEN);
                lbl.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                lbl.setPreferredSize(new Dimension(40, 40));
                lbl.setFont(new Font("Arial", Font.BOLD, 12));
                elfosLabels.put(i, lbl);
                panelDescanso.add(lbl);
            }

            // ═══ Panel 2: Taller ═══
            panelTaller = new JPanel(new FlowLayout(FlowLayout.CENTER, 6, 6));
            panelTaller.setBorder(BorderFactory.createTitledBorder("Taller (1 a la vez)"));
            panelTaller.setBackground(new Color(255, 255, 200));

            // ═══ Panel 3: Almacén ═══
            panelAlmacen = new JPanel(new BorderLayout());
            panelAlmacen.setBorder(BorderFactory.createTitledBorder("Almacén"));
            lblContador = new JLabel("Juguetes: 0", SwingConstants.CENTER);
            lblContador.setFont(new Font("Arial", Font.BOLD, 24));
            panelAlmacen.add(lblContador, BorderLayout.CENTER);

            // ═══ Panel 4: Estado de Noel ═══
            panelNoel = new JPanel(new BorderLayout());
            panelNoel.setBorder(BorderFactory.createTitledBorder("Papá Noel"));
            lblEstadoNoel = new JLabel("💤 Durmiendo...", SwingConstants.CENTER);
            lblEstadoNoel.setFont(new Font("Arial", Font.PLAIN, 18));
            panelNoel.add(lblEstadoNoel, BorderLayout.CENTER);
            panelNoel.setBackground(new Color(220, 220, 220));

            this.add(panelDescanso);
            this.add(panelTaller);
            this.add(panelAlmacen);
            this.add(panelNoel);
        }

        // ═══ Métodos de actualización (LLAMAR DESDE EDT) ═══

        public void elfoEntraTaller(int id) {
            JLabel lbl = elfosLabels.get(id);
            panelDescanso.remove(lbl);
            lbl.setBackground(Color.ORANGE);
            panelTaller.add(lbl);
            revalidate(); repaint();
        }

        public void elfoSaleTaller(int id, int totalJuguetes) {
            JLabel lbl = elfosLabels.get(id);
            panelTaller.remove(lbl);
            lbl.setBackground(Color.GREEN);
            panelDescanso.add(lbl);
            lblContador.setText("Juguetes: " + totalJuguetes);
            revalidate(); repaint();
        }

        public void noelRecoge() {
            lblEstadoNoel.setText("🎅 Recogiendo juguetes!");
            panelNoel.setBackground(Color.RED);
            revalidate(); repaint();
        }

        public void noelTermina() {
            lblEstadoNoel.setText("💤 Durmiendo...");
            panelNoel.setBackground(new Color(220, 220, 220));
            lblContador.setText("Juguetes: 0");
            revalidate(); repaint();
        }
    }

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ PASO 4: PRINCIPAL (main + crearGUI + iniciar)                         ║
    // ║                                                                        ║
    // ║  MEMORIZAR ESTE ORDEN:                                                 ║
    // ║  1. main → SwingUtilities.invokeLater(crearGUI)                       ║
    // ║  2. crearGUI → crear ventana + panel + llamar iniciar                 ║
    // ║  3. iniciar → crear monitor + crear hebras + start                    ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    static final int NUM_ELFOS = 6;
    static final int LOTE = 4;

    /**
     * FUNCIÓN PRINCIPAL.
     * 
     * IMPORTANTE: Toda la GUI se crea dentro de invokeLater.
     * Las hebras se crean DESPUÉS de la GUI (dentro de iniciar).
     */
    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║  TEMA 8: Patrón Completo de Examen                      ║");
        System.out.println("║  Monitor + Hebras + GUI                                  ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝\n");

        // PASO 1: Crear GUI en el EDT
        SwingUtilities.invokeLater(() -> crearGUI());
    }

    static void crearGUI() {
        // PASO 2.1: Crear ventana
        JFrame ventana = new JFrame("Fábrica de Juguetes - Examen Completo");
        
        // PASO 2.2: Crear panel
        PanelFabrica panel = new PanelFabrica(NUM_ELFOS);
        
        // PASO 2.3: Configurar ventana
        ventana.setContentPane(panel);
        ventana.pack();
        ventana.setMinimumSize(new Dimension(800, 500));
        ventana.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);

        // PASO 2.4: Iniciar lógica (DESPUÉS de setVisible)
        iniciar(panel);
    }

    static void iniciar(PanelFabrica panel) {
        // PASO 3.1: Crear monitor con referencia al panel
        FabricaJuguetes fabrica = new FabricaJuguetes(LOTE, panel);

        // PASO 3.2: Crear hebra de Papá Noel
        Thread hiloNoel = new Thread(new PapaNoel(fabrica));
        hiloNoel.setDaemon(true); // Se cierra con la ventana
        hiloNoel.start();

        // PASO 3.3: Crear hebras de elfos
        for (int i = 0; i < NUM_ELFOS; i++) {
            Thread hiloElfo = new Thread(new Elfo(i, fabrica));
            hiloElfo.setDaemon(true);
            hiloElfo.start();
        }
    }

    /*
     * ╔══════════════════════════════════════════════════════════════════════╗
     * ║ RESUMEN FINAL: CHECKLIST DEL EXAMEN                                ║
     * ╠══════════════════════════════════════════════════════════════════════╣
     * ║                                                                     ║
     * ║ MONITOR:                                                            ║
     * ║   □ Todos los métodos sincronizados → synchronized                  ║
     * ║   □ Esperas con while + wait (NUNCA if)                             ║
     * ║   □ Despertar con notifyAll (NUNCA notify)                          ║
     * ║   □ Trabajo LARGO fuera del synchronized                            ║
     * ║   □ GUI se actualiza con invokeLater                                ║
     * ║                                                                     ║
     * ║ HEBRAS:                                                             ║
     * ║   □ implements Runnable                                             ║
     * ║   □ Reciben monitor en constructor                                  ║
     * ║   □ run() con bucle (while o for)                                   ║
     * ║   □ sleep() para simular tiempo de trabajo                          ║
     * ║   □ try-catch InterruptedException                                  ║
     * ║                                                                     ║
     * ║ GUI (si se pide):                                                   ║
     * ║   □ extends JPanel                                                  ║
     * ║   □ Subpaneles con FlowLayout/GridLayout                            ║
     * ║   □ Map<id, JLabel> para etiquetas                                  ║
     * ║   □ setOpaque(true) para ver colores                                ║
     * ║   □ revalidate() + repaint() después de mover                       ║
     * ║   □ setBorder(createTitledBorder("..."))                            ║
     * ║                                                                     ║
     * ║ PRINCIPAL:                                                          ║
     * ║   □ SwingUtilities.invokeLater(() -> crearGUI())                    ║
     * ║   □ crearGUI: ventana + panel + pack + visible + iniciar            ║
     * ║   □ iniciar: monitor + hebras + start                               ║
     * ║   □ setDaemon(true) para que cierren con la ventana                 ║
     * ║   □ EXIT_ON_CLOSE                                                   ║
     * ║                                                                     ║
     * ║ ERRORES QUE CUESTAN PUNTOS:                                         ║
     * ║   ✗ if en vez de while antes de wait()                              ║
     * ║   ✗ notify en vez de notifyAll                                      ║
     * ║   ✗ Tocar GUI sin invokeLater                                       ║
     * ║   ✗ Olvidar revalidate()/repaint()                                  ║
     * ║   ✗ synchronized en el método que hace sleep largo                  ║
     * ║   ✗ Olvidar setOpaque(true) → no se ve el color                    ║
     * ║   ✗ Crear el monitor ANTES de la GUI (null pointer)                ║
     * ║   ✗ Usar == en vez de .equals() para comparar objetos              ║
     * ╚══════════════════════════════════════════════════════════════════════╝
     */
}
