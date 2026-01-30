package parciales.segundo_parcial.esqueletos.conGUI;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class Principal {
    static final int N = 10;

    static void crearSistema(Panel panel) {
        new Thread(() -> {
            Random r = new Random();
            SalaPapaNoel sala = new SalaPapaNoel();
            Generador.limpiar();

            // Crear los ninos
            Nino[] rnino = new Nino[N];
            for (int i = 0; i < N; i++)
                rnino[i] = new Nino(sala, panel, Generador.nombreAleatorio(), Generador.regaloAleatorio());

            Thread[] nino = new Thread[N];
            for (int i = 0; i < N; i++) {
                nino[i] = new Thread(rnino[i]);
            }

            // Crear a Papa Noel
            PapaNoel rPapaNoel = new PapaNoel(sala, panel);
            Thread papaNoel = new Thread(rPapaNoel);

            // Iniciar Papa Noel primero
            papaNoel.start();

            // Iniciar los ninos
            for (int i = 0; i < N; i++) {
                nino[i].start();
            }
        }).start();
    }

    static void crearGUI(String titulo) {
        JFrame ventana = new JFrame(titulo);
        Panel panel = new Panel();
        ventana.setContentPane(panel);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
        ventana.pack();
        ventana.setMinimumSize(new Dimension(400, 400));
        ventana.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        panel.getBotonIniciar().addActionListener(e -> {
            panel.limpia();
            crearSistema(panel);
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> crearGUI("Aplicacion Papa Noel"));
    }
}
