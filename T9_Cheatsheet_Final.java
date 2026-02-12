package REPASO_EXAMEN;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║  CHEATSHEET FINAL - TODO LO QUE NECESITAS PARA EL EXAMEN                 ║
 * ║  Parte 1: Lo que CAMBIA de un examen a otro (la miga)                     ║
 * ║  Parte 2: Esqueleto de CADA tipo de clase                                ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */

import java.util.*;
import java.util.concurrent.*;
import java.util.stream.Collectors;
import javax.swing.*;
import java.awt.*;

public class T9_Cheatsheet_Final {

// ╔══════════════════════════════════════════════════════════════════════════════╗
// ║                                                                            ║
// ║              PARTE 1: LO QUE CAMBIA DE UN EXAMEN A OTRO                   ║
// ║                                                                            ║
// ╚══════════════════════════════════════════════════════════════════════════════╝

// ═══════════════════════════════════════════════════════════════════════════════
// 1. MONITOR: Las condiciones del while
//    Esto es lo ÚNICO que cambia entre problemas. Patrón:
//
//    while (CONDICIÓN_PARA_NO_PODER_PASAR) {
//        wait();
//    }
//    VARIABLE = nuevo_valor;   // Cambiar estado
//    notifyAll();
//
//    EJEMPLOS REALES DE CONDICIONES:
//
//    Montaña Rusa - pasajero espera subir:
//        while (numPas >= C || !pEntradaAbierta)
//
//    Montaña Rusa - coche espera llenarse:
//        while (numPas < C)
//
//    Montaña Rusa - pasajero espera bajar:
//        while (!pSalidaAbierta)
//
//    Papá Noel - niño espera turno:
//        while (hayNinoEsperando)
//
//    Papá Noel - Noel espera carta:
//        while (cartaEntregada == null)
//
//    Papá Noel - niño espera regalo:
//        while (!regaloEntregado)
//
//    Moléculas H2O - hidrógeno espera:
//        while (colaH.size() < 2 || colaO.size() < 1)
//
//    Fábrica - elfo espera taller:
//        while (tallerOcupado || noelRecogiendo)
//
//    Fábrica - Noel espera lote:
//        while (juguetesListos < K)
//
//    TRUCO: Lee el enunciado y traduce
//    "X no puede hacer Y hasta que Z" → while (!Z) { wait(); }
// ═══════════════════════════════════════════════════════════════════════════════

// ═══════════════════════════════════════════════════════════════════════════════
// 2. MONITOR: Qué variables cambiar y cuándo
//
//    Después del while, SIEMPRE hay 2 cosas: cambiar estado + notifyAll()
//
//    ENTRAR a algo → marcar ocupado:
//        tallerOcupado = true;      // o numPas++, o colaH.add(id)
//
//    SALIR de algo → liberar + despertar:
//        tallerOcupado = false;     // o numPas--, o juguetesListos++
//        notifyAll();               // SIEMPRE después de cambiar estado
// ═══════════════════════════════════════════════════════════════════════════════

// ═══════════════════════════════════════════════════════════════════════════════
// 3. HEBRAS: El run() siempre es igual
//
//    public void run() {
//        try {
//            while (true) {              // o for (int i = 0; i < N; i++)
//                sleep(random);          // 1. Simular tiempo FUERA del monitor
//                monitor.metodoEntrar(id); // 2. Entrar (aquí dentro hay wait)
//                sleep(random);          // 3. Hacer trabajo FUERA del monitor
//                monitor.metodoSalir(id); // 4. Salir (aquí dentro hay notifyAll)
//            }
//        } catch (InterruptedException e) { }
//    }
//
//    Lo que cambia: los nombres de los métodos y cuántos hay
//    (a veces son 2, a veces 4 fases)
// ═══════════════════════════════════════════════════════════════════════════════

// ═══════════════════════════════════════════════════════════════════════════════
// 4. GUI: Mover etiqueta entre paneles
//
//    SIEMPRE lo mismo, solo cambian los nombres de los paneles:
//
//    JLabel lbl = elfosLabels.get(id);
//    panelOrigen.remove(lbl);
//    lbl.setBackground(Color.NUEVO);
//    panelDestino.add(lbl);
//    revalidate(); repaint();
// ═══════════════════════════════════════════════════════════════════════════════

// ═══════════════════════════════════════════════════════════════════════════════
// 5. PRINCIPAL: El orden exacto
//
//    main → invokeLater → crearGUI → iniciar
//
//    SwingUtilities.invokeLater(() -> crearGUI());
//
//    crearGUI: ventana → panel → contentPane → pack → visible → iniciar
//        ventana.setContentPane(panel);  // NO setContentPanel
//        ventana.pack();                 // CON paréntesis
//        ventana.setVisible(true);
//        iniciar(panel);
//
//    iniciar: monitor(panel) → hebras daemon → start
//        FabricaJuguetes fabrica = new FabricaJuguetes(K, panel);
//        Thread t = new Thread(new Elfo(i, fabrica));
//        t.setDaemon(true);
//        t.start();
// ═══════════════════════════════════════════════════════════════════════════════

// ═══════════════════════════════════════════════════════════════════════════════
// 6. ERRORES QUE CUESTAN PUNTOS RÁPIDO
//
//    MAL                          BIEN
//    setContentPanel              setContentPane
//    SwingUtilites                SwingUtilities
//    InteruptedException          InterruptedException
//    new Jlabel                   new JLabel
//    pack                         pack()
//    priavte                      private
//    if (...) wait()              while (...) wait()
//    notify()                     notifyAll()
//    panel.mover() desde hebra    SwingUtilities.invokeLater(() -> panel.mover())
// ═══════════════════════════════════════════════════════════════════════════════


// ╔══════════════════════════════════════════════════════════════════════════════╗
// ║                                                                            ║
// ║              PARTE 2: ESQUELETO DE CADA TIPO DE CLASE                     ║
// ║                                                                            ║
// ╚══════════════════════════════════════════════════════════════════════════════╝


// ═══════════════════════════════════════════════════════════════════════════════
// CLASE NORMAL (Producto, Cliente, Asignatura)
// Lo que cambia: los campos y POR CUÁL comparas
// ═══════════════════════════════════════════════════════════════════════════════

    static class ClaseNormal {
        private final String nombre;
        private final String referencia;  // ← Este es el campo de equals/hashCode

        public ClaseNormal(String nombre, String referencia) {
            this.nombre = nombre;
            this.referencia = referencia;
        }

        // equals: SIEMPRE este esqueleto, solo cambia el campo
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof ClaseNormal cn)) return false;  // instanceof con cast
            return referencia.equals(cn.referencia);           // ← CAMBIAR CAMPO
        }

        @Override
        public int hashCode() {
            return Objects.hashCode(referencia);               // ← MISMO CAMPO
        }

        @Override
        public String toString() {
            return nombre + " (" + referencia + ")";
        }

        public String nombre() { return nombre; }
        public String referencia() { return referencia; }
    }


// ═══════════════════════════════════════════════════════════════════════════════
// HERENCIA (ProductoRebajado extends Producto)
// Lo que cambia: qué campo añade y qué método sobreescribe
// ═══════════════════════════════════════════════════════════════════════════════

    static class ClaseHija extends ClaseNormal {
        private final double extra;

        public ClaseHija(String nombre, String ref, double extra) {
            super(nombre, ref);           // ← SIEMPRE llamar a super primero
            this.extra = extra;
        }

        @Override
        public String toString() {
            return super.toString() + " [extra=" + extra + "]";
            // super.metodo() + lo nuevo
        }
        // NO necesita sobreescribir equals/hashCode → los hereda del padre
    }


// ═══════════════════════════════════════════════════════════════════════════════
// Comparable (para ordenar en TreeSet/TreeMap/Collections.sort)
// Lo que cambia: por qué campo ordenas y en qué orden
// ═══════════════════════════════════════════════════════════════════════════════

    static class Posicion implements Comparable<Posicion> {
        private final int fila, col;

        public Posicion(int fila, int col) {
            this.fila = fila;
            this.col = col;
        }

        @Override
        public int compareTo(Posicion otra) {
            int cmp = Integer.compare(this.fila, otra.fila);  // Primero por fila
            if (cmp != 0) return cmp;
            return Integer.compare(this.col, otra.col);        // Luego por columna
        }

        @Override
        public boolean equals(Object o) {
            if (!(o instanceof Posicion p)) return false;
            return fila == p.fila && col == p.col;
        }

        @Override
        public int hashCode() { return Objects.hash(fila, col); }
    }


// ═══════════════════════════════════════════════════════════════════════════════
// EXCEPCIÓN CUSTOM
// Siempre lo mismo, solo cambia el nombre
// ═══════════════════════════════════════════════════════════════════════════════

    static class MiException extends RuntimeException {
        public MiException(String msg) { super(msg); }
        public MiException(String msg, Throwable causa) { super(msg, causa); }
    }
    // Uso: throw new MiException("dato inválido");


// ═══════════════════════════════════════════════════════════════════════════════
// ENUM CON ATRIBUTOS
// Lo que cambia: los valores y qué atributo tiene cada uno
// ═══════════════════════════════════════════════════════════════════════════════

    enum Elemento {
        HIDROGENO("H"),    // ← valores con argumento
        OXIGENO("O");

        private final String simbolo;
        Elemento(String simbolo) { this.simbolo = simbolo; }
        public String getSimbolo() { return simbolo; }
    }
    // Uso: Elemento.HIDROGENO.getSimbolo() → "H"
    // Iterar: for (Elemento e : Elemento.values())
    // Comparar: e == Elemento.HIDROGENO (con ==, NO .equals)


// ═══════════════════════════════════════════════════════════════════════════════
// RECORD
// Lo que cambia: qué campos tiene
// ═══════════════════════════════════════════════════════════════════════════════

    record Mensaje(String tipo, int emisor) {}
    // Te da GRATIS: constructor, .tipo(), .emisor(), equals, hashCode, toString
    // Acceso: msg.tipo()  (SIN get, solo el nombre del campo con paréntesis)


// ═══════════════════════════════════════════════════════════════════════════════
// GRAFO <T> (Map + Set)
// Estructura SIEMPRE igual
// ═══════════════════════════════════════════════════════════════════════════════

    static class Grafo<T> {
        private final Map<T, Set<T>> ady = new HashMap<>();

        // Añadir nodo
        void agregarNodo(T nodo) {
            ady.putIfAbsent(nodo, new HashSet<>());
        }

        // Añadir arista
        void agregarArista(T origen, T destino) {
            agregarNodo(origen);
            agregarNodo(destino);
            ady.get(origen).add(destino);
        }

        // Vecinos de un nodo
        Set<T> vecinos(T nodo) {
            return ady.getOrDefault(nodo, Set.of());
        }

        // Todos los nodos
        Set<T> nodos() { return ady.keySet(); }
    }


// ═══════════════════════════════════════════════════════════════════════════════
// DFS (Búsqueda en profundidad)
// SIEMPRE igual, solo cambia qué haces con cada nodo
// ═══════════════════════════════════════════════════════════════════════════════

    static <T> void dfs(Grafo<T> grafo, Set<T> visitados, T nodo) {
        if (visitados.contains(nodo)) return;    // Ya visitado → PARAR
        visitados.add(nodo);                      // Marcar
        for (T vecino : grafo.vecinos(nodo)) {    // Recorrer vecinos
            dfs(grafo, visitados, vecino);         // Recursión
        }
    }
    // Llamada inicial: Set<T> visitados = new HashSet<>(); dfs(grafo, visitados, inicio);


// ═══════════════════════════════════════════════════════════════════════════════
// CESTA / COLECCIÓN CON CONTEO (TreeMap/HashMap)
// Lo que cambia: qué tipo de Map y el Comparator
// ═══════════════════════════════════════════════════════════════════════════════

    static class Cesta {
        // TreeMap con orden personalizado:
        private final TreeMap<ClaseNormal, Integer> items =
            new TreeMap<>(Comparator.comparing(ClaseNormal::nombre));

        // Añadir con cantidad:
        void anadir(ClaseNormal p, int cantidad) {
            items.put(p, items.getOrDefault(p, 0) + cantidad);
        }

        // Recorrer pares:
        void recorrer() {
            for (Map.Entry<ClaseNormal, Integer> e : items.entrySet()) {
                ClaseNormal producto = e.getKey();
                int cantidad = e.getValue();
            }
        }
    }


// ═══════════════════════════════════════════════════════════════════════════════
// STREAMS (filtrar + transformar + recoger)
// Lo que cambia: qué filtras, qué extraes, cómo recoges
// ═══════════════════════════════════════════════════════════════════════════════

    static void ejemploStreams() {
        Set<String> nombres = new HashSet<>(List.of("Ana", "Bob", "Carlos"));

        // Filtrar y recoger
        List<String> largos = nombres.stream()
            .filter(n -> n.length() > 3)              // ← condición
            .collect(Collectors.toList());              // toSet, toList, toMap...

        // Sumar valores de un Map
        Map<String, Integer> precios = new HashMap<>();
        double total = precios.entrySet().stream()
            .mapToDouble(e -> e.getValue())
            .sum();
    }


// ═══════════════════════════════════════════════════════════════════════════════
// MONITOR (recurso compartido)
// Lo que cambia: LAS CONDICIONES y LAS VARIABLES
// ═══════════════════════════════════════════════════════════════════════════════

    static class Monitor {
        private boolean ocupado = false;
        private int contador = 0;
        private final int limite;
        private final MiPanel panel;

        public Monitor(int limite, MiPanel panel) {
            this.limite = limite;
            this.panel = panel;
        }

        public synchronized void entrar(int id) throws InterruptedException {
            while (ocupado) {                           // ← CONDICIÓN (lo que te piden)
                wait();
            }
            ocupado = true;                              // ← Cambiar estado

            if (panel != null) {
                SwingUtilities.invokeLater(() -> panel.moverAlTrabajo(id));
            }
        }

        public synchronized void salir(int id) {
            ocupado = false;                             // ← Restaurar estado
            contador++;

            if (panel != null) {
                SwingUtilities.invokeLater(() -> panel.moverAlDescanso(id, contador));
            }

            notifyAll();                                 // ← SIEMPRE
        }

        public synchronized void esperarLote() throws InterruptedException {
            while (contador < limite) {                  // ← Otra condición
                wait();
            }
        }

        public synchronized void resetear() {
            contador = 0;
            notifyAll();
        }
    }


// ═══════════════════════════════════════════════════════════════════════════════
// HEBRA (Runnable)
// Lo que cambia: cuántas fases y qué métodos del monitor llama
// ═══════════════════════════════════════════════════════════════════════════════

    static class Actor implements Runnable {
        private final int id;
        private final Monitor monitor;                   // ← el recurso compartido

        public Actor(int id, Monitor monitor) {
            this.id = id;
            this.monitor = monitor;
        }

        @Override
        public void run() {
            try {
                while (true) {
                    Thread.sleep((long)(Math.random() * 2000 + 500));  // fuera del monitor
                    monitor.entrar(id);                                 // ← fase 1
                    Thread.sleep((long)(Math.random() * 1500 + 500));  // fuera del monitor
                    monitor.salir(id);                                  // ← fase 2
                }
            } catch (InterruptedException e) { }
        }
    }


// ═══════════════════════════════════════════════════════════════════════════════
// Callable + Future (dividir trabajo)
// Lo que cambia: qué calcula y qué devuelve
// ═══════════════════════════════════════════════════════════════════════════════

    static class MiTarea implements Callable<Integer> {
        private final List<int[]> datos;

        public MiTarea(List<int[]> datos) {
            this.datos = datos;
        }

        @Override
        public Integer call() throws Exception {
            int max = Integer.MIN_VALUE;
            for (int[] fila : datos) {
                for (int val : fila) {
                    max = Math.max(max, val);
                }
            }
            return max;
        }
    }

    static void ejemploExecutor() throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(4);
        List<Future<Integer>> futuros = new ArrayList<>();

        // Dividir y enviar
        // futuros.add(pool.submit(new MiTarea(bloque)));

        // Recoger resultados
        for (Future<Integer> f : futuros) {
            int parcial = f.get();    // bloquea hasta resultado
        }

        pool.shutdown();              // OBLIGATORIO
    }


// ═══════════════════════════════════════════════════════════════════════════════
// BlockingQueue (comunicación entre hebras)
// Lo que cambia: tipo de mensaje y capacidad
// NO necesita synchronized
// ═══════════════════════════════════════════════════════════════════════════════

    static void ejemploBlockingQueue() throws InterruptedException {
        BlockingQueue<String> cola = new ArrayBlockingQueue<>(10);

        cola.put("msg");              // bloquea si llena
        String m = cola.take();       // bloquea si vacía
    }


// ═══════════════════════════════════════════════════════════════════════════════
// PANEL GUI
// Lo que cambia: cuántos subpaneles, qué layouts, qué colores
// ═══════════════════════════════════════════════════════════════════════════════

    static class MiPanel extends JPanel {
        private final JPanel zonaTrabajo;
        private final JPanel zonaDescanso;
        private final Map<Integer, JLabel> etiquetas = new HashMap<>();
        private final JLabel lblContador;

        public MiPanel(int numActores) {
            this.setLayout(new GridLayout(1, 3, 10, 10));
            this.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

            // Zona 1
            zonaDescanso = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 6));
            zonaDescanso.setBorder(BorderFactory.createTitledBorder("Descanso"));
            zonaDescanso.setBackground(new Color(200, 230, 255));

            // Crear etiquetas
            for (int i = 0; i < numActores; i++) {
                JLabel lbl = new JLabel("A" + i, SwingConstants.CENTER);
                lbl.setOpaque(true);                                // ← OBLIGATORIO
                lbl.setBackground(Color.GREEN);
                lbl.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                lbl.setPreferredSize(new Dimension(40, 40));
                lbl.setFont(new Font("Arial", Font.BOLD, 12));
                etiquetas.put(i, lbl);
                zonaDescanso.add(lbl);
            }

            // Zona 2
            zonaTrabajo = new JPanel(new FlowLayout(FlowLayout.CENTER, 6, 6));
            zonaTrabajo.setBorder(BorderFactory.createTitledBorder("Trabajo"));
            zonaTrabajo.setBackground(new Color(255, 255, 200));

            // Zona 3 (contador)
            JPanel zonaInfo = new JPanel(new BorderLayout());
            zonaInfo.setBorder(BorderFactory.createTitledBorder("Info"));
            lblContador = new JLabel("0", SwingConstants.CENTER);
            lblContador.setFont(new Font("Arial", Font.BOLD, 24));
            zonaInfo.add(lblContador, BorderLayout.CENTER);

            this.add(zonaDescanso);
            this.add(zonaTrabajo);
            this.add(zonaInfo);
        }

        // Mover al trabajo (LLAMAR DESDE EDT con invokeLater)
        public void moverAlTrabajo(int id) {
            JLabel lbl = etiquetas.get(id);
            zonaDescanso.remove(lbl);
            lbl.setBackground(Color.ORANGE);
            zonaTrabajo.add(lbl);
            revalidate(); repaint();              // ← OBLIGATORIO
        }

        // Mover al descanso (LLAMAR DESDE EDT con invokeLater)
        public void moverAlDescanso(int id, int total) {
            JLabel lbl = etiquetas.get(id);
            zonaTrabajo.remove(lbl);
            lbl.setBackground(Color.GREEN);
            zonaDescanso.add(lbl);
            lblContador.setText(String.valueOf(total));
            revalidate(); repaint();              // ← OBLIGATORIO
        }
    }


// ═══════════════════════════════════════════════════════════════════════════════
// MAIN CON GUI (SIEMPRE IGUAL)
// ═══════════════════════════════════════════════════════════════════════════════

    static final int NUM_ACTORES = 6;
    static final int LIMITE = 4;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> crearGUI());
    }

    static void crearGUI() {
        JFrame v = new JFrame("Título");
        MiPanel p = new MiPanel(NUM_ACTORES);
        v.setContentPane(p);                                   // NO setContentPanel
        v.pack();                                               // CON ()
        v.setMinimumSize(new Dimension(800, 500));
        v.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        v.setLocationRelativeTo(null);
        v.setVisible(true);
        iniciar(p);
    }

    static void iniciar(MiPanel p) {
        Monitor m = new Monitor(LIMITE, p);

        for (int i = 0; i < NUM_ACTORES; i++) {
            Thread t = new Thread(new Actor(i, m));
            t.setDaemon(true);                                  // Se cierra con ventana
            t.start();
        }
    }


// ═══════════════════════════════════════════════════════════════════════════════
// SwingWorker
// Lo que cambia: tipo de resultado y qué hace en background
// ═══════════════════════════════════════════════════════════════════════════════

    static class MiWorker extends SwingWorker<List<Integer>, Void> {
        private final List<Integer> datos;

        public MiWorker(List<Integer> datos) {
            this.datos = datos;
        }

        @Override
        protected List<Integer> doInBackground() throws Exception {
            // Hacer trabajo largo aquí. NO tocar GUI.
            Collections.sort(datos);
            return datos;
        }

        @Override
        protected void done() {
            try {
                List<Integer> resultado = get();       // obtener resultado
                // Actualizar GUI aquí (estás en EDT)
                System.out.println("Listo: " + resultado.size() + " elementos");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
    // Uso: new MiWorker(datos).execute();
    // Un worker NO se reutiliza → crear uno nuevo cada vez


// ═══════════════════════════════════════════════════════════════════════════════
// MergeSort (puede caer solo)
// ═══════════════════════════════════════════════════════════════════════════════

    static List<Integer> mergeSort(List<Integer> lista) {
        if (lista.size() <= 1) return lista;                    // CASO BASE

        int mitad = lista.size() / 2;
        List<Integer> izq = mergeSort(new ArrayList<>(lista.subList(0, mitad)));
        List<Integer> der = mergeSort(new ArrayList<>(lista.subList(mitad, lista.size())));

        return merge(izq, der);
    }

    static List<Integer> merge(List<Integer> izq, List<Integer> der) {
        List<Integer> resultado = new ArrayList<>();
        int i = 0, j = 0;

        while (i < izq.size() && j < der.size()) {
            if (izq.get(i) <= der.get(j)) {
                resultado.add(izq.get(i++));
            } else {
                resultado.add(der.get(j++));
            }
        }
        while (i < izq.size()) resultado.add(izq.get(i++));   // Resto izquierda
        while (j < der.size()) resultado.add(der.get(j++));   // Resto derecha

        return resultado;
    }

}
