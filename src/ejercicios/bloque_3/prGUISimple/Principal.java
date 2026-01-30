package ejercicios.bloque_3.prGUISimple;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

/**
 * Controlador con SwingWorker que maneja los eventos de la interfaz gráfica.
 * Incluye barra de progreso y actualizaciones en tiempo real.
 */
class ControladorConWorker implements ActionListener, PropertyChangeListener {

    private final PanelPrincipalWorker panel;
    private SwingWorker<Void, String> trabajadorActual;

    public ControladorConWorker(PanelPrincipalWorker panel) {
        this.panel = panel;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "SI":
                panel.setMensaje("Sí pulsado");
                panel.appendTexto("Has respondido: SÍ\n");
                break;
            case "NO":
                panel.setMensaje("No pulsado");
                panel.appendTexto("Has respondido: NO\n");
                break;
            case "CALCULAR_HASTA":
                calcularPrimosHasta();
                break;
            case "CALCULAR_PRIMEROS":
                calcularPrimerosPrimos();
                break;
            case "CANCELAR":
                cancelarCalculo();
                break;
            case "LIMPIAR":
                panel.limpiarArea();
                panel.setProgreso(0);
                panel.setMensaje("Área limpiada");
                break;
            default:
                panel.setMensaje("Acción desconocida");
        }
    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        if ("progress".equals(evt.getPropertyName())) {
            int progreso = (Integer) evt.getNewValue();
            panel.setProgreso(progreso);
        }
    }

    private void calcularPrimosHasta() {
        try {
            int n = panel.getNumeroPrimos();
            if (n < 2) {
                panel.setMensaje("Introduce un número mayor o igual a 2");
                return;
            }

            cancelarTrabajadorAnterior();
            prepararInterfazParaCalculo();
            panel.appendTexto("═══ Números primos hasta " + n + " ═══\n");

            trabajadorActual = new SwingWorker<Void, String>() {
                private int contadorPrimos = 0;

                @Override
                protected Void doInBackground() throws Exception {
                    StringBuilder primos = new StringBuilder();
                    int primosEnLinea = 0;

                    for (int i = 2; i <= n && !isCancelled(); i++) {
                        if (Primos.esPrimo(i)) {
                            primos.append(String.format("%8d", i));
                            contadorPrimos++;
                            primosEnLinea++;

                            if (primosEnLinea >= 8) {
                                primos.append("\n");
                                primosEnLinea = 0;
                            }

                            if (contadorPrimos % 5 == 0) {
                                publish(primos.toString());
                                primos.setLength(0);
                                primosEnLinea = 0;
                            }
                        }

                        setProgress((int) ((i * 100.0) / n));

                        if (n < 10000 && i % 100 == 0) {
                            Thread.sleep(1);
                        }
                    }

                    if (!primos.isEmpty()) {
                        publish(primos.toString());
                    }

                    return null;
                }

                @Override
                protected void process(java.util.List<String> chunks) {
                    for (String chunk : chunks) {
                        panel.appendTexto(chunk);
                    }
                }

                @Override
                protected void done() {
                    finalizarCalculo(contadorPrimos, "primos hasta " + n);
                }
            };

            ejecutarTrabajador();

        } catch (NumberFormatException ex) {
            panel.setMensaje("Error: Introduce un número válido");
            restaurarInterfaz();
        }
    }

    private void calcularPrimerosPrimos() {
        try {
            int n = panel.getNumeroPrimos();
            if (n < 1) {
                panel.setMensaje("Introduce un número mayor o igual a 1");
                return;
            }

            cancelarTrabajadorAnterior();
            prepararInterfazParaCalculo();
            panel.appendTexto("═══ Los primeros " + n + " números primos ═══\n");

            trabajadorActual = new SwingWorker<Void, String>() {
                private int contadorPrimos = 0;

                @Override
                protected Void doInBackground() throws Exception {
                    StringBuilder primos = new StringBuilder();
                    int primosEnLinea = 0;
                    int candidato = 2;

                    while (contadorPrimos < n && !isCancelled()) {
                        if (Primos.esPrimo(candidato)) {
                            primos.append(String.format("%8d", candidato));
                            contadorPrimos++;
                            primosEnLinea++;

                            if (primosEnLinea >= 8) {
                                primos.append("\n");
                                primosEnLinea = 0;
                            }

                            setProgress(contadorPrimos * 100 / n);

                            if (contadorPrimos % 5 == 0) {
                                publish(primos.toString());
                                primos.setLength(0);
                                primosEnLinea = 0;
                            }
                        }
                        candidato++;
                    }

                    if (!primos.isEmpty()) {
                        publish(primos.toString());
                    }

                    return null;
                }

                @Override
                protected void process(java.util.List<String> chunks) {
                    for (String chunk : chunks) {
                        panel.appendTexto(chunk);
                    }
                }

                @Override
                protected void done() {
                    finalizarCalculo(contadorPrimos, "primeros primos");
                }
            };

            ejecutarTrabajador();

        } catch (NumberFormatException ex) {
            panel.setMensaje("Error: Introduce un número válido");
            restaurarInterfaz();
        }
    }

    private void cancelarTrabajadorAnterior() {
        if (trabajadorActual != null && !trabajadorActual.isDone()) {
            trabajadorActual.cancel(true);
        }
    }

    private void prepararInterfazParaCalculo() {
        panel.habilitarCancelar(true);
        panel.habilitarCalcular(false);
        panel.setProgreso(0);
        panel.setProgresoIndeterminado(false);
        panel.setMensaje("Calculando...");
    }

    private void restaurarInterfaz() {
        panel.habilitarCancelar(false);
        panel.habilitarCalcular(true);
    }

    private void ejecutarTrabajador() {
        trabajadorActual.addPropertyChangeListener(this);
        trabajadorActual.execute();
    }

    private void finalizarCalculo(int contadorPrimos, String descripcion) {
        restaurarInterfaz();

        if (trabajadorActual.isCancelled()) {
            panel.appendTexto("\n⚠️ [CÁLCULO CANCELADO]\n");
            panel.setMensaje("Cálculo cancelado - " + contadorPrimos + " primos encontrados");
        } else {
            panel.setProgreso(100);
            panel.appendTexto("\n✓ Se encontraron " + contadorPrimos + " números primos\n");
            panel.setMensaje("✓ Completado: " + contadorPrimos + " " + descripcion);
        }
    }

    private void cancelarCalculo() {
        if (trabajadorActual != null && !trabajadorActual.isDone()) {
            trabajadorActual.cancel(true);
            panel.setMensaje("Cancelando...");
        }
    }
}

/**
 * Clase de utilidades para cálculos con números primos.
 */
class Primos {

    public static boolean esPrimo(int n) {
        if (n < 2) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }
}

/**
 * Panel principal con barra de progreso.
 */
class PanelPrincipalWorker extends JPanel {

    // Componentes de interfaz
    private final JButton btnSi = new JButton("Sí");
    private final JButton btnNo = new JButton("No");
    private final JLabel lblPrimos = new JLabel("N:");
    private final JTextField txtNumeroPrimos = new JTextField(8);
    private final JButton btnCalcularHasta = new JButton("Primos hasta N");
    private final JButton btnCalcularPrimeros = new JButton("Primeros N primos");
    private final JButton btnLimpiar = new JButton("Limpiar");
    private final JButton btnCancelar = new JButton("Cancelar");
    private final JTextArea areaTexto = new JTextArea(15, 40);
    private final JLabel lblMensaje = new JLabel("GUI creada correctamente");
    private final JProgressBar barraProgreso = new JProgressBar(0, 100);
    private final JLabel lblStatus = new JLabel();

    public PanelPrincipalWorker() {
        this.setLayout(new BorderLayout(5, 5));
        this.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        inicializarComponentes();
    }

    private void inicializarComponentes() {
        // Panel Norte (Controles)
        JPanel panelNorte = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        panelNorte.setBorder(BorderFactory.createEtchedBorder());

        JLabel lblPregunta = new JLabel("¿Es verdad?");

        // Configurar tooltips
        btnSi.setToolTipText("Responder afirmativamente");
        btnNo.setToolTipText("Responder negativamente");
        txtNumeroPrimos.setToolTipText("Introduce un número entero positivo");
        btnCalcularHasta.setToolTipText("Calcula todos los primos desde 2 hasta N");
        btnCalcularPrimeros.setToolTipText("Calcula los primeros N números primos");
        btnCancelar.setToolTipText("Cancela el cálculo en progreso");
        btnLimpiar.setToolTipText("Limpia el área de resultados");

        btnCancelar.setEnabled(false);

        panelNorte.add(lblPregunta);
        panelNorte.add(btnSi);
        panelNorte.add(btnNo);
        panelNorte.add(Box.createHorizontalStrut(20));
        panelNorte.add(lblPrimos);
        panelNorte.add(txtNumeroPrimos);
        panelNorte.add(btnCalcularHasta);
        panelNorte.add(btnCalcularPrimeros);
        panelNorte.add(btnCancelar);
        panelNorte.add(btnLimpiar);

        this.add(panelNorte, BorderLayout.NORTH);

        // Panel Centro (Área de texto)
        areaTexto.setEditable(false);
        areaTexto.setFont(new Font("Monospaced", Font.PLAIN, 12));
        areaTexto.setLineWrap(true);
        areaTexto.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(areaTexto);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        this.add(scrollPane, BorderLayout.CENTER);

        // Panel Sur (Estado y progreso)
        JPanel panelSur = new JPanel(new BorderLayout(5, 5));

        // Fila de estado
        JPanel filaEstado = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        lblMensaje.setForeground(Color.BLUE);
        filaEstado.add(new JLabel("Estado:"));
        filaEstado.add(lblMensaje);

        // Fila de progreso
        JPanel filaProgreso = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        filaProgreso.setBorder(BorderFactory.createEtchedBorder());

        barraProgreso.setStringPainted(true);
        barraProgreso.setString("0%");
        barraProgreso.setPreferredSize(new Dimension(400, 25));

        actualizarStatus();
        lblStatus.setFont(new Font("Monospaced", Font.BOLD, 12));

        filaProgreso.add(lblStatus);
        filaProgreso.add(barraProgreso);

        panelSur.add(filaEstado, BorderLayout.NORTH);
        panelSur.add(filaProgreso, BorderLayout.CENTER);

        this.add(panelSur, BorderLayout.SOUTH);
    }

    public void setControlador(ControladorConWorker ctr) {
        btnSi.setActionCommand("SI");
        btnSi.addActionListener(ctr);

        btnNo.setActionCommand("NO");
        btnNo.addActionListener(ctr);

        btnCalcularHasta.setActionCommand("CALCULAR_HASTA");
        btnCalcularHasta.addActionListener(ctr);

        btnCalcularPrimeros.setActionCommand("CALCULAR_PRIMEROS");
        btnCalcularPrimeros.addActionListener(ctr);

        btnLimpiar.setActionCommand("LIMPIAR");
        btnLimpiar.addActionListener(ctr);

        btnCancelar.setActionCommand("CANCELAR");
        btnCancelar.addActionListener(ctr);

        txtNumeroPrimos.setActionCommand("CALCULAR_HASTA");
        txtNumeroPrimos.addActionListener(ctr);
    }

    public void setMensaje(String mensaje) {
        lblMensaje.setText(mensaje);
    }

    public int getNumeroPrimos() {
        return Integer.parseInt(txtNumeroPrimos.getText().trim());
    }

    public void appendTexto(String texto) {
        areaTexto.append(texto);
        areaTexto.setCaretPosition(areaTexto.getDocument().getLength());
    }

    public void limpiarArea() {
        areaTexto.setText("");
    }

    public void habilitarCancelar(boolean habilitar) {
        btnCancelar.setEnabled(habilitar);
    }

    public void habilitarCalcular(boolean habilitar) {
        btnCalcularHasta.setEnabled(habilitar);
        btnCalcularPrimeros.setEnabled(habilitar);
    }

    public void setProgreso(int valor) {
        barraProgreso.setValue(valor);
        barraProgreso.setString(valor + "%");
        actualizarStatus();
    }

    public void setProgresoIndeterminado(boolean indeterminado) {
        barraProgreso.setIndeterminate(indeterminado);
    }

    private void actualizarStatus() {
        int progreso = barraProgreso.getValue();
        lblStatus.setText(String.format("Progreso: %d%%", progreso));
    }
}

/**
 * Clase principal.
 */
public class Principal {

    private static void crearYMostrarGUI() {
        JFrame ventana = new JFrame("Calculadora de Primos con SwingWorker");

        PanelPrincipalWorker panel = new PanelPrincipalWorker();
        ControladorConWorker controlador = new ControladorConWorker(panel);
        panel.setControlador(controlador);

        ventana.setContentPane(panel);
        ventana.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        ventana.pack();
        ventana.setLocationRelativeTo(null);
        ventana.setMinimumSize(new Dimension(850, 500));
        ventana.setVisible(true);
    }

    public static void main(String[] args) {
        // Configurar look and feel del sistema
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("No se pudo establecer el Look and Feel del sistema");
        }

        SwingUtilities.invokeLater(Principal::crearYMostrarGUI);
    }
}