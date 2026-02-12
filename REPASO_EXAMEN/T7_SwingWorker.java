package REPASO_EXAMEN;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║  TEMA 7: SwingWorker Y TAREAS EN SEGUNDO PLANO                            ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║  Conceptos: SwingWorker<T,V>, doInBackground(), done(), publish(),        ║
 * ║  process(), MergeSort en background, mantener GUI responsive              ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║  Fuente: proyecto_01/Principal.java (Worker con MergeSort)                ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */

import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;
import java.util.concurrent.*;

public class T7_SwingWorker {

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ SECCIÓN 1: ¿QUÉ ES SwingWorker?                                      ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    /*
     * PROBLEMA: Si haces una tarea larga en el EDT, la GUI se CONGELA.
     * SOLUCIÓN: SwingWorker ejecuta trabajo pesado en background
     *           y actualiza la GUI de forma segura al terminar.
     * 
     * ╔══════════════════════════════════════════════════════════════╗
     * ║ SwingWorker<T, V>                                          ║
     * ║                                                              ║
     * ║   T → Tipo del RESULTADO final (devuelto por doInBackground) ║
     * ║   V → Tipo de resultados INTERMEDIOS (publish/process)       ║
     * ║                                                              ║
     * ║ Métodos principales:                                         ║
     * ║   doInBackground() → Se ejecuta en OTRA hebra (background)   ║
     * ║   done()           → Se ejecuta en EDT al terminar           ║
     * ║   publish(V...)    → Envía datos intermedios al EDT          ║
     * ║   process(List<V>) → Recibe datos intermedios en EDT         ║
     * ║   get()            → Obtener resultado (bloqueante)          ║
     * ║   execute()        → Iniciar el worker                       ║
     * ╚══════════════════════════════════════════════════════════════╝
     * 
     * FLUJO:
     *   1. Crear SwingWorker
     *   2. worker.execute() → llama doInBackground() en background
     *   3. doInBackground() trabaja y puede llamar publish() 
     *   4. Al terminar doInBackground() → se llama done() en EDT
     *   5. En done() → get() para obtener resultado y actualizar GUI
     */

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ SECCIÓN 2: MERGESORT CON SwingWorker                                  ║
    // ║ (Patrón del Proyecto 01 - ConcurLab)                                  ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    /**
     * Worker que ordena una lista usando MergeSort en background.
     * 
     * SwingWorker<List<Integer>, Void>:
     *   - Resultado final = List<Integer> (lista ordenada)
     *   - Sin resultados intermedios = Void
     */
    static class WorkerMergeSort extends SwingWorker<List<Integer>, Void> {
        private final List<Integer> datos;
        private final JTextArea area;
        private final long tiempoInicio;

        public WorkerMergeSort(List<Integer> datos, JTextArea area) {
            this.datos = new ArrayList<>(datos); // Copia para no modificar original
            this.area = area;
            this.tiempoInicio = System.currentTimeMillis();
        }

        /**
         * doInBackground() → Se ejecuta en OTRA hebra, NO en el EDT.
         * Aquí va el trabajo pesado.
         * NO se debe tocar la GUI directamente aquí.
         */
        @Override
        protected List<Integer> doInBackground() throws Exception {
            return mergeSort(datos);
        }

        /**
         * done() → Se ejecuta en el EDT cuando doInBackground() termina.
         * AQUÍ sí puedes actualizar la GUI.
         */
        @Override
        protected void done() {
            try {
                List<Integer> resultado = get(); // Obtener resultado
                long tiempo = System.currentTimeMillis() - tiempoInicio;

                // Actualizar GUI (estamos en EDT, es seguro)
                area.append("Ordenamiento completado en " + tiempo + "ms\n");
                area.append("Primeros 10 elementos: ");
                for (int i = 0; i < Math.min(10, resultado.size()); i++) {
                    area.append(resultado.get(i) + " ");
                }
                area.append("\n");
            } catch (InterruptedException | ExecutionException e) {
                area.append("Error: " + e.getMessage() + "\n");
            }
        }
    }

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ SECCIÓN 3: ALGORITMO MERGESORT (Recursivo)                            ║
    // ║ ¡CUIDADO! Puede caer en examen independientemente de SwingWorker     ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    /**
     * MergeSort: Algoritmo de ordenación por mezcla.
     * 
     * IDEA:
     *   1. Si la lista tiene 0 o 1 elementos → ya está ordenada
     *   2. Dividir la lista por la mitad
     *   3. Ordenar cada mitad recursivamente
     *   4. Mezclar las dos mitades ordenadas
     * 
     * Complejidad: O(n log n) siempre
     */
    static List<Integer> mergeSort(List<Integer> lista) {
        // CASO BASE: lista de 0 o 1 elementos ya está ordenada
        if (lista.size() <= 1) {
            return lista;
        }

        // DIVIDIR: Partir por la mitad
        int mitad = lista.size() / 2;
        List<Integer> izquierda = new ArrayList<>(lista.subList(0, mitad));
        List<Integer> derecha = new ArrayList<>(lista.subList(mitad, lista.size()));

        // CONQUISTAR: Ordenar recursivamente cada mitad
        izquierda = mergeSort(izquierda);
        derecha = mergeSort(derecha);

        // COMBINAR: Mezclar las dos mitades ordenadas
        return merge(izquierda, derecha);
    }

    /**
     * Mezclar dos listas ordenadas en una sola lista ordenada.
     * 
     * TÉCNICA: Dos índices que avanzan comparando elementos.
     * 
     *   izq:  [1, 3, 5]     der:  [2, 4, 6]
     *          ^                    ^
     *   1 < 2 → tomar 1
     * 
     *   izq:  [1, 3, 5]     der:  [2, 4, 6]
     *             ^                 ^
     *   3 > 2 → tomar 2
     * 
     *   ... etc → resultado [1, 2, 3, 4, 5, 6]
     */
    static List<Integer> merge(List<Integer> izq, List<Integer> der) {
        List<Integer> resultado = new ArrayList<>();
        int i = 0, j = 0;

        // Comparar y tomar el menor de cada lista
        while (i < izq.size() && j < der.size()) {
            if (izq.get(i) <= der.get(j)) {
                resultado.add(izq.get(i));
                i++;
            } else {
                resultado.add(der.get(j));
                j++;
            }
        }

        // Añadir los que quedan (solo una de las dos tendrá elementos)
        while (i < izq.size()) resultado.add(izq.get(i++));
        while (j < der.size()) resultado.add(der.get(j++));

        return resultado;
    }

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ SECCIÓN 4: SwingWorker CON PUBLISH/PROCESS (Progreso intermedio)      ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    /**
     * Ejemplo de SwingWorker con resultados INTERMEDIOS.
     * 
     * SwingWorker<String, Integer>:
     *   - Resultado final = String (mensaje)
     *   - Resultados intermedios = Integer (porcentaje de progreso)
     */
    static class WorkerConProgreso extends SwingWorker<String, Integer> {
        private final JProgressBar barra;
        private final JLabel estado;

        public WorkerConProgreso(JProgressBar barra, JLabel estado) {
            this.barra = barra;
            this.estado = estado;
        }

        @Override
        protected String doInBackground() throws Exception {
            for (int i = 0; i <= 100; i += 5) {
                Thread.sleep(200); // Simular trabajo
                publish(i);        // ← Enviar progreso al EDT
            }
            return "¡Tarea completada!";
        }

        /**
         * process() → Recibe los valores publicados, EN EL EDT.
         * Puede recibir VARIOS valores acumulados (no se llama por cada publish).
         */
        @Override
        protected void process(List<Integer> valores) {
            // Tomar el último valor publicado
            int progreso = valores.get(valores.size() - 1);
            barra.setValue(progreso);
            estado.setText("Progreso: " + progreso + "%");
        }

        @Override
        protected void done() {
            try {
                estado.setText(get()); // "¡Tarea completada!"
            } catch (Exception e) {
                estado.setText("Error: " + e.getMessage());
            }
        }
    }

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ SECCIÓN 5: MERGESORT CONCURRENTE CON ExecutorService                  ║
    // ║ (Variante más avanzada - divide en tareas paralelas)                  ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    /**
     * MergeSort paralelo usando ExecutorService + Callable.
     * 
     * IDEA: Las dos mitades se ordenan en paralelo usando un pool de hilos.
     * PATRÓN: Similar al divide-submit-collect de T5.
     */
    static List<Integer> mergeSortParalelo(List<Integer> lista, ExecutorService pool) 
            throws Exception {
        if (lista.size() <= 1000) {
            // Para listas pequeñas, ordenar secuencialmente (sin overhead)
            return mergeSort(lista);
        }

        int mitad = lista.size() / 2;
        List<Integer> izq = new ArrayList<>(lista.subList(0, mitad));
        List<Integer> der = new ArrayList<>(lista.subList(mitad, lista.size()));

        // Enviar las dos mitades al pool como tareas
        Future<List<Integer>> futIzq = pool.submit(() -> mergeSortParalelo(izq, pool));
        Future<List<Integer>> futDer = pool.submit(() -> mergeSortParalelo(der, pool));

        // Esperar resultados y mezclar
        return merge(futIzq.get(), futDer.get());
    }

    /*
     * ╔════════════════════════════════════════════════════════════════════════╗
     * ║ RESUMEN: CHEATSHEET SwingWorker                                       ║
     * ╠════════════════════════════════════════════════════════════════════════╣
     * ║                                                                       ║
     * ║ CREAR:                                                                ║
     * ║   SwingWorker<Resultado, Intermedio> w = new SwingWorker<>() {        ║
     * ║       protected Resultado doInBackground() { ... }                    ║
     * ║       protected void done() { Resultado r = get(); ... }              ║
     * ║   };                                                                  ║
     * ║                                                                       ║
     * ║ EJECUTAR:                                                             ║
     * ║   w.execute();                                                        ║
     * ║                                                                       ║
     * ║ CON PROGRESO:                                                         ║
     * ║   doInBackground() → publish(valor)                                   ║
     * ║   process(List<V>) → actualizar barra/estado                          ║
     * ║                                                                       ║
     * ║ ERRORES COMUNES:                                                      ║
     * ║   ✗ Tocar GUI en doInBackground()  → NO, usar publish()              ║
     * ║   ✗ Olvidar try-catch en done()    → get() lanza excepciones         ║
     * ║   ✗ Olvidar llamar execute()       → El worker no arranca            ║
     * ║   ✗ Crear nuevo worker para re-run → Un worker NO se reutiliza       ║
     * ║                                                                       ║
     * ║ CUÁNDO USAR:                                                          ║
     * ║   → Tarea larga (ordenar, buscar, descargar)                          ║
     * ║   → Necesitas mantener la GUI responsive                              ║
     * ║   → Resultado se muestra en la GUI al terminar                        ║
     * ╚════════════════════════════════════════════════════════════════════════╝
     */

    // ═══════════════════════════════════════════════════════════════════════
    // MAIN
    // ═══════════════════════════════════════════════════════════════════════

    public static void main(String[] args) {
        System.out.println("╔═══════════════════════════════════════════════════════╗");
        System.out.println("║  TEMA 7: SwingWorker - Demo con MergeSort            ║");
        System.out.println("╚═══════════════════════════════════════════════════════╝\n");

        // Test rápido de MergeSort
        List<Integer> datos = new ArrayList<>();
        Random rnd = new Random();
        for (int i = 0; i < 20; i++) datos.add(rnd.nextInt(100));
        System.out.println("Original:  " + datos);
        System.out.println("Ordenado:  " + mergeSort(datos));

        // Demo GUI con SwingWorker
        SwingUtilities.invokeLater(() -> {
            JFrame ventana = new JFrame("Demo SwingWorker");
            JPanel panel = new JPanel(new BorderLayout());

            JTextArea area = new JTextArea(10, 40);
            area.setEditable(false);
            area.setFont(new Font("Monospaced", Font.PLAIN, 12));

            JProgressBar barra = new JProgressBar(0, 100);
            barra.setStringPainted(true);

            JLabel estado = new JLabel("Listo");
            JButton btnOrdenar = new JButton("Ordenar 100.000 números");
            JButton btnProgreso = new JButton("Demo Progreso");

            btnOrdenar.addActionListener(e -> {
                // Generar datos aleatorios
                List<Integer> d = new ArrayList<>();
                for (int i = 0; i < 100_000; i++) d.add(rnd.nextInt(1_000_000));
                area.append("Iniciando MergeSort de " + d.size() + " elementos...\n");

                // Crear y ejecutar SwingWorker
                WorkerMergeSort worker = new WorkerMergeSort(d, area);
                worker.execute(); // ← ¡NO BLOQUEA la GUI!
            });

            btnProgreso.addActionListener(e -> {
                barra.setValue(0);
                WorkerConProgreso worker = new WorkerConProgreso(barra, estado);
                worker.execute();
            });

            JPanel botones = new JPanel(new FlowLayout());
            botones.add(btnOrdenar);
            botones.add(btnProgreso);

            panel.add(new JScrollPane(area), BorderLayout.CENTER);
            panel.add(barra, BorderLayout.NORTH);
            panel.add(botones, BorderLayout.SOUTH);
            panel.add(estado, BorderLayout.PAGE_START);

            ventana.setContentPane(panel);
            ventana.pack();
            ventana.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);
        });
    }
}
