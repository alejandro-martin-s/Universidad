package proyectos.proyecto_02.prTIPSimulator;

import javax.swing.*;
import java.awt.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Interfaz funcional para configuraciones de nodos (como la de la profesora).
 */
interface Configuracion {
    void iniciarConf(Panel panel);
}

/**
 * Panel de la GUI para visualizar el protocolo TIP.
 * Muestra áreas de texto para cada nodo y un botón para iniciar.
 */
public class Panel extends JPanel implements TipListener {
    private final JTextArea[] areas;
    private final JButton iniciar = new JButton("Iniciar");
    private Nodo[] nodos;
    private final int N; // Número de nodos
    private int nodosTerminados = 0;
    private ExecutorService executor;
    private Configuracion configuracion;

    /**
     * Constructor del panel con configuración (como el de la profesora).
     * @param N Número de nodos en el sistema
     * @param conf Configuración a utilizar
     */
    public Panel(int N, Configuracion conf) {
        this.N = N;
        this.configuracion = conf;
        this.areas = new JTextArea[N];
        this.nodos = new Nodo[N];
        
        this.setLayout(new BorderLayout(10, 10));
        
        // Panel superior con las áreas de texto de los nodos
        JPanel panelNodos = new JPanel(new GridLayout(1, N, 10, 10));
        panelNodos.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        for (int i = 0; i < N; i++) {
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
        
        // Panel inferior con el botón
        JPanel panelBoton = new JPanel(new FlowLayout(FlowLayout.CENTER));
        iniciar.setFont(new Font("Arial", Font.BOLD, 14));
        iniciar.setPreferredSize(new Dimension(150, 40));
        iniciar.addActionListener(e -> {
            limpia();
            configuracion.iniciarConf(this);
            iniciar.setEnabled(false);
        });
        panelBoton.add(iniciar);
        
        this.add(panelBoton, BorderLayout.SOUTH);
    }

    /**
     * Constructor simple del panel (para compatibilidad).
     * @param N Número de nodos en el sistema
     */
    public Panel(int N) {
        this(N, panel -> CrearNodos.inicializar(panel, panel.nodos, panel.executor));
    }

    /**
     * Escribe texto en el área de un nodo específico (método público como el de la profesora).
     */
    public void escribe(int i, String texto) {
        SwingUtilities.invokeLater(() -> {
            areas[i].append(texto + "\n");
            // Auto-scroll al final
            areas[i].setCaretPosition(areas[i].getDocument().getLength());
        });
    }

    /**
     * Limpia todas las áreas de texto.
     */
    private void limpia() {
        for (int i = 0; i < N; i++) {
            areas[i].setText("");
            areas[i].setBackground(Color.WHITE);
        }
        nodosTerminados = 0;
    }

    /**
     * Pone en marcha el algoritmo TIP (método antiguo, mantenido por compatibilidad).
     */
    private void iniciar() {
        limpia();
        iniciar.setEnabled(false);
        
        // Crear un ejecutor para los nodos
        executor = Executors.newFixedThreadPool(N);
        
        // Inicializar la configuración de nodos
        CrearNodos.inicializar(this, nodos, executor);
        
        escribe(0, "Sistema iniciado...");
    }

    /**
     * Cambia el color del área del nodo líder (como el de la profesora).
     */
    public void heGanado(int i) {
        SwingUtilities.invokeLater(() -> {
            areas[i].append("[Nodo " + i + "]: soy el líder\n");
            areas[i].setBackground(Color.GREEN);
            iniciar.setEnabled(true);
        });
    }

    /**
     * Cambia el color del área de los nodos no líderes (como el de la profesora).
     */
    public void hePerdido(int i) {
        SwingUtilities.invokeLater(() -> {
            areas[i].append("[Nodo " + i + "]: no soy el líder\n");
            areas[i].setBackground(Color.PINK);
        });
    }

    /**
     * Registra los nodos para poder acceder a ellos (mantenido por compatibilidad).
     */
    public void setNodos(Nodo[] nodos) {
        this.nodos = nodos;
    }

    // ============= Implementación de TipListener =============

    @Override
    public void mensajeEnviado(Mensaje m, int emisor) {
        SwingUtilities.invokeLater(() -> escribe(emisor, "[Nodo " + emisor + "]: envía " + m.tipo()));
    }

    @Override
    public void mensajeRecibido(Mensaje m, int receptor) {
        SwingUtilities.invokeLater(() -> escribe(receptor, "[Nodo " + receptor + "]: recibe " + m.tipo() + " de " + m.emisor()));
    }

    @Override
    public void cambioEstado(Estado estado, int nodo) {
        SwingUtilities.invokeLater(() -> {
            if (estado == Estado.soyLider) {
                heGanado(nodo);
            } else if (estado == Estado.noSoyLider) {
                hePerdido(nodo);
            }
        });
    }
}
