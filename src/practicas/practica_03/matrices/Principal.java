package practicas.practica_03.matrices;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class Principal {

    public static void main(String[] args) throws InterruptedException, ExecutionException, IOException {

        String nombre = "matriz1.txt";
        
        // Generar la matriz si no existe (para pruebas)
        java.io.File f = new java.io.File("matrices/" + nombre);
        if (!f.exists()) {
            System.out.println("Generando matriz de prueba...");
            GeneradorMatriz.crearMatriz(1000, 1000, nombre);
        }

        int TAM_BLOQUE = 100;
        int NUM_HILOS = Runtime.getRuntime().availableProcessors();
        ExecutorService ex = Executors.newFixedThreadPool(NUM_HILOS);

        List<Future<Integer>> futuros = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("matrices/" + nombre))) {
            String linea;
            List<String> lineas = new ArrayList<>(TAM_BLOQUE);

            Instant inicio = Instant.now();

            while ((linea = br.readLine()) != null) {
                lineas.add(linea);
                if (lineas.size() == TAM_BLOQUE) {
                    futuros.add(ex.submit(new Tarea(new ArrayList<>(lineas))));
                    lineas.clear();
                }
            }

            if (!lineas.isEmpty()) {
                futuros.add(ex.submit(new Tarea(new ArrayList<>(lineas))));
            }

            int maximo = Integer.MIN_VALUE;
            for (Future<Integer> futuro : futuros) {
                int valor = futuro.get();
                if (valor > maximo) {
                    maximo = valor;
                }
            }

            Instant fin = Instant.now();
            Duration tiempo = Duration.between(inicio, fin);

            System.out.println("El valor máximo de la matriz es: " + maximo);
            System.out.println("Tiempo transcurrido: " + tiempo.toMillis() + " ms");
            System.out.println("Hilos utilizados: " + NUM_HILOS);

        } finally {
            ex.shutdown();
        }
    }
}
