package ejercicios.bloque_2.interrupciones_y_ejecutores.prQuijote;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.Collectors;

public class Main {

    // Método para añadir una palabra al mapa (suma 1)
    public static void nuevaPalabra(Map<String, Integer> mapa, String pal) {
        mapa.merge(pal, 1, Integer::sum);
    }

    // Método para combinar dos mapas sumando las frecuencias
    public static void reduce(Map<String, Integer> m1, Map<String, Integer> m2) {
        for (Map.Entry<String, Integer> entry : m2.entrySet()) {
            m1.merge(entry.getKey(), entry.getValue(), Integer::sum);
        }
    }

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        // Ruta relativa asumiendo ejecución desde la raíz del proyecto (src)
        // Ajustar si es necesario según el Working Directory del IDE
        String rutaBase = "src/ejercicios/bloque_2/interrupciones_y_ejecutores/prQuijote/capitulosQuijote/";
        
        // Verificar si la ruta existe, si no intentar ruta corta (por si se ejecuta desde la carpeta del paquete)
        if (!new File(rutaBase).exists()) {
            rutaBase = "capitulosQuijote/";
        }

        ExecutorService ex = Executors.newFixedThreadPool(10);
        List<Callable<Map<String, Integer>>> tareas = new ArrayList<>();

        for (int i = 1; i <= 14; i++) {
            int finalI = i;
            String finalRutaBase = rutaBase;
            tareas.add(() -> {
                Map<String, Integer> mapa = new HashMap<>();
                File archivo = new File(finalRutaBase + "Capitulo" + finalI + ".txt");
                
                if (!archivo.exists()) {
                    System.err.println("No se encuentra el archivo: " + archivo.getAbsolutePath());
                    return mapa;
                }

                try (Scanner sc = new Scanner(archivo)) {
                    while (sc.hasNext()) {
                        String palabra = sc.next();
                        // Limpiar puntuación y pasar a minúsculas
                        palabra = palabra.replaceAll("[^a-zA-ZáéíóúüñÁÉÍÓÚÜÑ]", "").toLowerCase();
                        if (!palabra.isEmpty()) {
                            nuevaPalabra(mapa, palabra);
                        }
                    }
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                }
                return mapa;
            });
        }

        List<Future<Map<String, Integer>>> mapas = ex.invokeAll(tareas);
        Map<String, Integer> mapaGlobal = new HashMap<>();
        
        for (Future<Map<String, Integer>> futuro : mapas) {
            reduce(mapaGlobal, futuro.get());
        }

        ex.shutdown();

        if (mapaGlobal.isEmpty()) {
            System.out.println("No se han procesado palabras.");
            return;
        }

        // 1. Frecuencia máxima
        int maximo = mapaGlobal.values().stream()
                .max(Integer::compare)
                .orElse(0);

        System.out.println("Frecuencia máxima: " + maximo);

        // 2. Palabras más frecuentes
        List<String> palabrasMasFrecuentes = mapaGlobal.entrySet().stream()
                .filter(entry -> entry.getValue() == maximo)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());

        System.out.println("Palabras más frecuentes: " + palabrasMasFrecuentes);

        // 3. Frecuencia de 'quijote'
        System.out.println("Frecuencia de 'quijote': " + mapaGlobal.getOrDefault("quijote", 0));

        // 4. Longitud de la palabra más larga
        int maxLongitud = mapaGlobal.keySet().stream()
                .mapToInt(String::length)
                .max()
                .orElse(0);
        
        System.out.println("Longitud máxima: " + maxLongitud);

        // 5. Palabra más larga (una de ellas)
        Optional<String> palabraMasLarga = mapaGlobal.keySet().stream()
                .max(Comparator.comparingInt(String::length));
        
        System.out.println("Una palabra de longitud máxima: " + palabraMasLarga.orElse(""));

        // 6. Palabras de longitud 16 (o la máxima encontrada)
        List<String> palabrasLargas = mapaGlobal.keySet().stream()
                .filter(s -> s.length() == maxLongitud)
                .collect(Collectors.toList());
        
        System.out.println("Palabras con longitud " + maxLongitud + ": " + palabrasLargas);
    }
}
