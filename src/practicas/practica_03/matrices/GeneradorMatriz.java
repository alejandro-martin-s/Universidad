package practicas.practica_03.matrices;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class GeneradorMatriz {

    public static void crearMatriz(int filas, int columnas, String nombre) throws IOException {
        Random r = new Random();
        // Asegurar que el directorio matrices existe
        java.io.File dir = new java.io.File("matrices");
        if (!dir.exists()) {
            dir.mkdirs();
        }
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("matrices/" + nombre))) {
            for (int i = 0; i < filas; i++) {
                StringBuilder sb = new StringBuilder("");
                for (int j = 0; j < columnas; j++) {
                    int valor = r.nextInt(1_000_000);
                    sb.append(valor).append(" ");
                }
                writer.write(sb.toString());
                writer.newLine();
            }
        }
    }

    public static void main(String[] args) throws IOException {
        crearMatriz(10_000, 10_000, "matriz1.txt");
        System.out.println("Matriz generada en matrices/matriz1.txt");
    }
}
