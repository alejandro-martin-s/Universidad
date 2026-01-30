package parciales.segundo_parcial.esqueletos.conGUI;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class Panel extends JPanel {

    private final JTextArea areaPapaNoel;
    private final JTextArea areaNinos;
    private final JButton iniciar = new JButton("Iniciar");

    public Panel() {
        this.setLayout(new BorderLayout());

        areaPapaNoel = new JTextArea(30, 50);
        TitledBorder borderPapaNoel = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                "Log Papa Noel"
        );
        borderPapaNoel.setTitleColor(Color.WHITE);
        areaPapaNoel.setBorder(borderPapaNoel);
        areaPapaNoel.setEditable(false);
        areaPapaNoel.setBackground(new Color(139, 0, 0));
        areaPapaNoel.setForeground(Color.white);

        TitledBorder borderNinos = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                "Log Ninos"
        );
        borderNinos.setTitleColor(Color.WHITE);

        areaNinos = new JTextArea(30, 50);
        areaNinos.setEditable(false);
        areaNinos.setBackground(new Color(0, 100, 0));
        areaNinos.setBorder(borderNinos);
        areaNinos.setForeground(Color.white);

        JPanel panelCentro = new JPanel();
        panelCentro.add(new JScrollPane(areaPapaNoel));
        panelCentro.add(new JScrollPane(areaNinos));

        this.add(panelCentro, BorderLayout.CENTER);
        this.add(iniciar, BorderLayout.NORTH);
    }

    public void escribeNino(String nombre, String texto) {
        SwingUtilities.invokeLater(() -> areaNinos.append("[" + nombre + "]: " + texto + "\n"));
    }

    public void escribePapaNoel(String texto) {
        SwingUtilities.invokeLater(() -> areaPapaNoel.append("[Papa Noel]: " + texto + "\n"));
    }

    public void limpia() {
        areaNinos.setText("");
        areaPapaNoel.setText("");
    }

    public JButton getBotonIniciar() {
        return iniciar;
    }
}
