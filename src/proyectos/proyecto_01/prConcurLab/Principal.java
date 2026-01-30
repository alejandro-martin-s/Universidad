package proyectos.proyecto_01.prConcurLab;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ExecutionException;

/**
 * Worker que realiza la ordenación en segundo plano usando MergeSort (Mezcla).
 * Optimizado para mejor rendimiento y experiencia de usuario.
 */
class Worker extends SwingWorker<List<Integer>, Void> {

    private final Panel panel;
    private final List<Integer> datos;

    public Worker(Panel panel, List<Integer> datos) {
        this.panel = panel;
        this.datos = new ArrayList<>(datos); // Copia defensiva
    }

    @Override
    protected List<Integer> doInBackground() throws Exception {
        // Simular trabajo pesado solo una vez al inicio
        // Esto permite ver que el botón se deshabilita sin hacer la espera excesiva
        Thread.sleep(300);
        return ordenar(datos);
    }

    @Override
    protected void done() {
        try {
            List<Integer> resultado = get();
            panel.actualizaOrdenado(resultado);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            JOptionPane.showMessageDialog(panel,
                    "Ordenación interrumpida",
                    "Error",
                    JOptionPane.WARNING_MESSAGE);
        } catch (ExecutionException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(panel,
                    "Error al ordenar: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Algoritmo de ordenación MergeSort recursivo optimizado.
     * Sin delays innecesarios en cada llamada recursiva.
     */
    private List<Integer> ordenar(List<Integer> lista) {
        if (lista.size() <= 1) {
            return new ArrayList<>(lista);
        }

        int medio = lista.size() / 2;

        // Crear copias explícitas para evitar problemas con subList()
        List<Integer> izquierda = new ArrayList<>(lista.subList(0, medio));
        List<Integer> derecha = new ArrayList<>(lista.subList(medio, lista.size()));

        // Dividir y conquistar
        izquierda = ordenar(izquierda);
        derecha = ordenar(derecha);

        return mezclar(izquierda, derecha);
    }

    /**
     * Mezcla dos listas ordenadas en una sola lista ordenada.
     */
    private List<Integer> mezclar(List<Integer> izq, List<Integer> der) {
        List<Integer> resultado = new ArrayList<>(izq.size() + der.size());
        int i = 0, j = 0;

        while (i < izq.size() && j < der.size()) {
            if (izq.get(i) <= der.get(j)) {
                resultado.add(izq.get(i));
                i++;
            } else {
                resultado.add(der.get(j));
                j++;
            }
        }

        // Añadir los restantes
        while (i < izq.size()) resultado.add(izq.get(i++));
        while (j < der.size()) resultado.add(der.get(j++));

        return resultado;
    }
}

/**
 * Panel principal según diagrama UML.
 * Versión mejorada con constantes, mejor manejo de recursos y validaciones.
 */
class Panel extends JPanel {

    // Constantes
    private static final int MAX_VALUE = 1000;
    private static final int MIN_DELAY = 50;
    private static final int MAX_DELAY = 2000;
    private static final int DELAY_STEP = 50;
    private static final int INITIAL_DELAY = 300;
    private static final Color COLOR_BASE = new Color(220, 220, 220);
    private static final Color COLOR_RESALTADO = new Color(255, 255, 100);
    private static final Color COLOR_BORDE = new Color(100, 100, 100);

    // Atributos del UML
    private final int N;
    private final JLabel[][] cuadro;

    // Componentes auxiliares
    private final Random random;
    private Timer timer;  // CAMBIADO: ya no es final
    private int delay;

    // Estado de la celda resaltada
    private int filaResaltada = -1;
    private int colResaltada = -1;

    // Controles de interfaz
    private JCheckBox chkSecuencial;
    private JButton btnOrdenar;
    private JButton btnReiniciar;
    private JLabel lblStatus;

    // Control de secuencia
    private int nextFila = 0;
    private int nextCol = 0;

    public Panel(int N) {
        if (N <= 0) {
            throw new IllegalArgumentException("N debe ser mayor que 0");
        }

        this.N = N;
        this.cuadro = new JLabel[N][N];
        this.random = new Random();
        this.delay = INITIAL_DELAY;

        this.setLayout(new BorderLayout());
        this.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // PRIMERO: inicializar componentes (sin llamar a reiniciar aún)
        inicializarComponentes();

        // SEGUNDO: crear el timer DESPUÉS de inicializar componentes
        timer = new Timer(delay, e -> actualiza());

        // TERCERO: ahora sí, inicializar valores (esto usará el timer ya creado)
        reiniciar();

        // CUARTO: arrancar el timer
        timer.start();
    }

    /**
     * Inicializa todos los componentes de la interfaz
     */
    private void inicializarComponentes() {
        // Panel Norte (Controles superiores)
        JPanel panelNorte = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        panelNorte.setBorder(BorderFactory.createEtchedBorder());

        chkSecuencial = new JCheckBox("Modo secuencia");
        chkSecuencial.setToolTipText("Activa el recorrido secuencial de la cuadrícula");

        btnReiniciar = new JButton("Reiniciar");
        btnReiniciar.setToolTipText("Genera nuevos números aleatorios");
        btnReiniciar.addActionListener(e -> reiniciar());

        btnOrdenar = new JButton("Ordenar");
        btnOrdenar.setToolTipText("Ordena los números de menor a mayor");
        btnOrdenar.addActionListener(e -> actualizaOrdenar());

        panelNorte.add(chkSecuencial);
        panelNorte.add(btnReiniciar);
        panelNorte.add(btnOrdenar);
        this.add(panelNorte, BorderLayout.NORTH);

        // Panel Centro (Cuadrícula)
        JPanel panelCentro = new JPanel(new GridLayout(N, N, 2, 2));
        panelCentro.setBackground(COLOR_BORDE);
        panelCentro.setBorder(BorderFactory.createLineBorder(COLOR_BORDE, 2));

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                cuadro[i][j] = crearCelda();
                panelCentro.add(cuadro[i][j]);
            }
        }

        // ELIMINADO: reiniciar() - se llamará desde el constructor después de crear el timer
        this.add(panelCentro, BorderLayout.CENTER);

        // Panel Sur (Control de velocidad)
        JPanel panelSur = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        panelSur.setBorder(BorderFactory.createEtchedBorder());

        JButton btnLento = new JButton("⊖ Más Lento");
        btnLento.setToolTipText("Disminuye la velocidad de actualización");
        btnLento.addActionListener(e -> cambiarVelocidad(DELAY_STEP));

        JButton btnRapido = new JButton("⊕ Más Rápido");
        btnRapido.setToolTipText("Aumenta la velocidad de actualización");
        btnRapido.addActionListener(e -> cambiarVelocidad(-DELAY_STEP));

        lblStatus = new JLabel(formatearStatus());
        lblStatus.setFont(new Font("Monospaced", Font.BOLD, 12));

        panelSur.add(btnLento);
        panelSur.add(lblStatus);
        panelSur.add(btnRapido);
        this.add(panelSur, BorderLayout.SOUTH);
    }

    /**
     * Crea una celda (JLabel) con las propiedades por defecto
     */
    private JLabel crearCelda() {
        JLabel celda = new JLabel("", SwingConstants.CENTER);
        celda.setOpaque(true);
        celda.setBackground(COLOR_BASE);
        celda.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1));
        celda.setFont(new Font("Arial", Font.BOLD, 14));
        return celda;
    }

    /**
     * Formatea el texto del estado
     */
    private String formatearStatus() {
        return String.format("Velocidad: %d ms | %.1f act/s",
                delay,
                1000.0 / delay);
    }

    // --- MÉTODOS DEL UML ---

    /**
     * Captura el estado actual de todos los números de la cuadrícula
     */
    private List<Integer> foto() {
        List<Integer> lista = new ArrayList<>(N * N);
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                String texto = cuadro[i][j].getText();
                try {
                    lista.add(Integer.parseInt(texto));
                } catch (NumberFormatException e) {
                    // Esto no debería ocurrir nunca si el código funciona correctamente
                    System.err.println("Error parseando celda [" + i + "][" + j + "]: " + texto);
                    lista.add(0);
                }
            }
        }
        return lista;
    }

    /**
     * Reinicia la cuadrícula con valores aleatorios
     */
    private void reiniciar() {
        // Reiniciar lógica secuencial
        nextFila = 0;
        nextCol = 0;

        // Limpiar resaltado previo
        limpiarResaltado();

        // Rellenar con valores aleatorios
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                cuadro[i][j].setText(String.valueOf(random.nextInt(MAX_VALUE)));
                cuadro[i][j].setBackground(COLOR_BASE);
            }
        }

        // Reactivar controles
        habilitarControles(true);

        // CAMBIADO: verificar que timer no sea null antes de usarlo
        if (timer != null && !timer.isRunning()) {
            timer.start();
        }
    }

    /**
     * Limpia el resaltado de la celda actual
     */
    private void limpiarResaltado() {
        if (filaResaltada != -1 && colResaltada != -1) {
            colorearCelda(filaResaltada, colResaltada, COLOR_BASE);
            filaResaltada = -1;
            colResaltada = -1;
        }
    }

    /**
     * Cambia el color de una celda específica
     */
    private void colorearCelda(int fila, int columna, Color color) {
        if (fila >= 0 && fila < N && columna >= 0 && columna < N) {
            cuadro[fila][columna].setBackground(color);
        }
    }

    /**
     * Actualiza una celda de forma aleatoria
     */
    private void actualizaAleatorio() {
        limpiarResaltado();

        // Nueva posición aleatoria
        filaResaltada = random.nextInt(N);
        colResaltada = random.nextInt(N);

        procesarCelda(filaResaltada, colResaltada);
    }

    /**
     * Actualiza la siguiente celda en secuencia
     */
    private void actualizaSecuencia() {
        limpiarResaltado();

        filaResaltada = nextFila;
        colResaltada = nextCol;

        procesarCelda(filaResaltada, colResaltada);

        // Calcular siguiente posición
        nextCol++;
        if (nextCol >= N) {
            nextCol = 0;
            nextFila++;
            if (nextFila >= N) {
                nextFila = 0; // Vuelta al inicio
            }
        }
    }

    /**
     * Procesa (resalta e incrementa) una celda específica
     */
    private void procesarCelda(int fila, int columna) {
        colorearCelda(fila, columna, COLOR_RESALTADO);

        String texto = cuadro[fila][columna].getText();
        int valor = Integer.parseInt(texto);
        int nuevoValor = (valor + 1) % MAX_VALUE;
        cuadro[fila][columna].setText(String.valueOf(nuevoValor));
    }

    /**
     * Actualización periódica llamada por el Timer
     */
    private void actualiza() {
        if (chkSecuencial.isSelected()) {
            actualizaSecuencia();
        } else {
            actualizaAleatorio();
        }
    }

    /**
     * Inicia el proceso de ordenación usando SwingWorker
     */
    private void actualizaOrdenar() {
        // Deshabilitar controles durante la ordenación
        habilitarControles(false);

        // Pausar la animación
        timer.stop();

        // Limpiar resaltado
        limpiarResaltado();

        // Crear y lanzar el Worker
        Worker worker = new Worker(this, foto());
        worker.execute();
    }

    /**
     * Recibe la lista ordenada y actualiza la GUI
     */
    public void actualizaOrdenado(List<Integer> listaOrdenada) {
        if (listaOrdenada == null || listaOrdenada.size() != N * N) {
            System.err.println("Error: lista ordenada inválida");
            return;
        }

        int k = 0;
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                cuadro[i][j].setText(String.valueOf(listaOrdenada.get(k)));
                cuadro[i][j].setBackground(COLOR_BASE);
                k++;
            }
        }

        // Rehabilitar controles
        habilitarControles(true);

        // Reiniciar el timer automáticamente
        timer.start();
    }

    /**
     * Habilita o deshabilita los controles de la interfaz
     */
    private void habilitarControles(boolean habilitar) {
        btnOrdenar.setEnabled(habilitar);
        btnReiniciar.setEnabled(habilitar);
        chkSecuencial.setEnabled(habilitar);
    }

    /**
     * Cambia la velocidad de actualización
     */
    private void cambiarVelocidad(int delta) {
        delay = Math.max(MIN_DELAY, Math.min(MAX_DELAY, delay + delta));
        timer.setDelay(delay);
        lblStatus.setText(formatearStatus());
    }

    /**
     * Detiene el timer al destruir el panel (buena práctica)
     */
    public void detener() {
        if (timer != null && timer.isRunning()) {
            timer.stop();
        }
    }
}

/**
 * Clase Principal
 */
public class Principal {

    private static final int TAMANO_CUADRICULA = 10;
    private static final int ANCHO_VENTANA = 650;
    private static final int ALTO_VENTANA = 700;

    /**
     * Crea y configura la interfaz gráfica
     */
    public static void crearGUI(JFrame frame) {
        Panel panel = new Panel(TAMANO_CUADRICULA);

        frame.setContentPane(panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setTitle("ConcurLab - Aplicación Integradora DSDC");
        frame.setSize(ANCHO_VENTANA, ALTO_VENTANA);
        frame.setLocationRelativeTo(null); // Centrar en pantalla
        frame.setResizable(true);

        // Detener el timer al cerrar la ventana
        frame.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                panel.detener();
            }
        });

        frame.setVisible(true);
    }

    public static void main(String[] args) {
        // Configurar look and feel del sistema
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Si falla, usar el look and feel por defecto
            System.err.println("No se pudo establecer el Look and Feel del sistema");
        }

        // Crear la GUI en el Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame();
            crearGUI(frame);
        });
    }
}