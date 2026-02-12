package REPASO_EXAMEN;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║  TEMA 2: COLECCIONES, GENÉRICOS Y ESTRUCTURAS DE DATOS                    ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║  Conceptos: Map, Set, List, TreeMap, HashMap, HashSet, Genéricos <T>,      ║
 * ║  Streams, Comparator, getOrDefault, entrySet, forEach, DFS                ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║  Fuente: Grafo<T>, GrafoUniversidad, Cesta, PlataformaCompras            ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */

import java.util.*;
import java.util.stream.Collectors;

public class T2_Colecciones_Genericos {

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ SECCIÓN 1: CLASE GENÉRICA - Grafo<T>                                 ║
    // ║ Estructura: Map<T, Set<T>> (lista de adyacencia)                     ║
    // ║ PATRÓN MUY FRECUENTE EN EXÁMENES                                     ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    /**
     * GRAFO DIRIGIDO GENÉRICO
     * 
     * Un grafo se representa como un Map donde:
     * - Cada CLAVE es un nodo
     * - Cada VALOR es un Set con los vecinos (nodos destino)
     * 
     * Ejemplo visual:
     *   A → {B, C}
     *   B → {C}
     *   C → {}
     * 
     * Esto significa: A apunta a B y C, B apunta a C, C no apunta a nadie
     */
    static class Grafo<T> {
        // Map<nodo, conjunto_de_vecinos>
        private Map<T, Set<T>> listaAdy;

        public Grafo() {
            listaAdy = new HashMap<>();
        }

        // Añadir nodo (sin aristas todavía)
        public void nuevoNodo(T nodo) {
            if (!listaAdy.containsKey(nodo)) {
                listaAdy.put(nodo, new HashSet<>());
            }
        }

        // Añadir arista dirigida: origen → destino
        public void nuevaArista(T org, T dest) {
            // Validar que ambos nodos existen
            if (!listaAdy.containsKey(org))
                throw new RuntimeException("Nodo origen no existe");
            if (!listaAdy.containsKey(dest))
                throw new RuntimeException("Nodo destino no existe");
            listaAdy.get(org).add(dest);
        }

        // Obtener vecinos de un nodo (copia defensiva con new HashSet)
        public Set<T> vecinos(T nodo) {
            if (!listaAdy.containsKey(nodo))
                throw new RuntimeException("Nodo no existe");
            return new HashSet<>(listaAdy.get(nodo)); // ← COPIA DEFENSIVA
        }

        // ¿Existe la arista org → dest?
        public boolean existe(T org, T dest) {
            if (!listaAdy.containsKey(org) || !listaAdy.containsKey(dest))
                return false;
            return listaAdy.get(org).contains(dest);
        }

        // Eliminar un nodo y TODAS sus aristas (entrantes y salientes)
        public void eliminaNodo(T nodo) {
            listaAdy.remove(nodo); // Quitar nodo y sus aristas salientes
            // Quitar de las aristas de otros nodos (aristas entrantes)
            for (Set<T> vecinos : listaAdy.values()) {
                vecinos.remove(nodo);
            }
        }

        // Devolver TODOS los nodos (copia defensiva)
        public Set<T> nodos() {
            return new HashSet<>(listaAdy.keySet());
        }

        // Mostrar el grafo completo
        public void mostrarGrafo() {
            // entrySet() → iterar sobre pares (clave, valor) del Map
            for (Map.Entry<T, Set<T>> entrada : listaAdy.entrySet()) {
                T nodo = entrada.getKey();
                Set<T> vecinos = entrada.getValue();
                for (T vecino : vecinos) {
                    System.out.println("  " + nodo + " → " + vecino);
                }
            }
        }
    }

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ SECCIÓN 2: USO DE GRAFO + ALGORITMO DFS (Búsqueda en profundidad)   ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    /**
     * Entidad para usar como nodo del grafo.
     * Implementa equals/hashCode basado en 'codigo'.
     */
    static class Asignatura {
        private final String codigo;
        private final String nombre;
        private final int curso;

        public Asignatura(String codigo, String nombre, int curso) {
            this.codigo = codigo;
            this.nombre = nombre;
            this.curso = curso;
        }

        public String codigo() { return codigo; }
        public String nombre() { return nombre; }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            return Objects.equals(codigo, ((Asignatura) o).codigo);
        }

        @Override
        public int hashCode() { return Objects.hash(codigo); }

        @Override
        public String toString() { return codigo + " - " + nombre + " (" + curso + ")"; }
    }

    /**
     * DFS (Depth-First Search) - ALGORITMO CLAVE
     * 
     * Recorre todos los nodos alcanzables desde un nodo inicial.
     * Usa un Set de 'visitados' para evitar ciclos infinitos.
     * 
     * PATRÓN:
     *   void dfs(Set<T> visitados, T nodo) {
     *       if (visitados.contains(nodo)) return;  // Ya visitado → parar
     *       visitados.add(nodo);                     // Marcar como visitado
     *       for (T vecino : grafo.vecinos(nodo)) {   // Recorrer vecinos
     *           dfs(visitados, vecino);               // Llamada recursiva
     *       }
     *   }
     */
    static Set<Asignatura> encontrarPrerrequisitos(Grafo<Asignatura> grafo, Asignatura objetivo) {
        Set<Asignatura> prerreqs = new HashSet<>();

        for (Asignatura asig : grafo.nodos()) {
            Set<Asignatura> alcanzables = new HashSet<>();
            dfs(grafo, alcanzables, asig);
            // Si desde 'asig' puedo llegar al 'objetivo', entonces 'asig' es prerrequisito
            if (alcanzables.contains(objetivo) && !asig.equals(objetivo)) {
                prerreqs.add(asig);
            }
        }
        return prerreqs;
    }

    static void dfs(Grafo<Asignatura> grafo, Set<Asignatura> visitados, Asignatura nodo) {
        if (visitados.contains(nodo)) return;   // ← CONDICIÓN DE PARADA
        visitados.add(nodo);                     // ← MARCAR VISITADO
        for (Asignatura vecino : grafo.vecinos(nodo)) {
            dfs(grafo, visitados, vecino);       // ← RECURSIÓN
        }
    }

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ SECCIÓN 3: TreeMap CON COMPARATOR PERSONALIZADO                      ║
    // ║ (Patrón: Cesta del parcial)                                          ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    /**
     * CESTA DE COMPRAS - Demuestra:
     * - TreeMap con Comparator personalizado → ordenación custom
     * - getOrDefault() → evitar null al leer valores
     * - entrySet() → iterar sobre pares (clave, valor)
     * - StringBuilder para construir strings
     */
    static class Cesta {
        // TreeMap ordena las claves automáticamente
        // El Comparator compara por nombre del producto (alfabético)
        private Map<String, Integer> productos = new TreeMap<>(
            (ref1, ref2) -> ref1.compareToIgnoreCase(ref2)
        );
        private Map<String, Double> precios = new HashMap<>();

        public void addProducto(String referencia, String nombre, double precio, int cantidad) {
            if (cantidad <= 0) return;
            // getOrDefault: si no existe devuelve 0 (evita null)
            productos.put(referencia, productos.getOrDefault(referencia, 0) + cantidad);
            precios.put(referencia, precio);
        }

        public void removeProducto(String referencia, int cantidad) {
            if (!productos.containsKey(referencia))
                throw new RuntimeException("Producto no está en la cesta");
            int actual = productos.get(referencia);
            if (cantidad >= actual) {
                productos.remove(referencia);    // Eliminar completamente
            } else {
                productos.put(referencia, actual - cantidad); // Reducir cantidad
            }
        }

        public double precioTotal() {
            double total = 0;
            // entrySet() → itera sobre pares {clave=referencia, valor=cantidad}
            for (Map.Entry<String, Integer> entry : productos.entrySet()) {
                total += precios.get(entry.getKey()) * entry.getValue();
            }
            return total;
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder("Cesta:\n");
            for (Map.Entry<String, Integer> entry : productos.entrySet()) {
                sb.append("  ").append(entry.getValue())
                  .append(" x ").append(entry.getKey())
                  .append(" = ").append(String.format("%.2f€", precios.get(entry.getKey()) * entry.getValue()))
                  .append("\n");
            }
            sb.append("  TOTAL: ").append(String.format("%.2f€", precioTotal()));
            return sb.toString();
        }
    }

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ SECCIÓN 4: GESTIÓN CON Map<Cliente, Cesta> + Set<Cliente>            ║
    // ║ + Streams                                                            ║
    // ║ (Patrón: PlataformaCompras)                                          ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    /**
     * PLATAFORMA - Demuestra:
     * - HashMap para asociar clientes con cestas
     * - HashSet para conjunto de clientes únicos
     * - Streams: filter, map, collect
     * - Manejo de excepciones en lógica de negocio
     */
    static class Plataforma {
        private Map<String, Cesta> comprasActivas = new HashMap<>(); // dni → cesta
        private Set<String> todosLosDNIs = new HashSet<>();
        private Map<String, Boolean> esVip = new HashMap<>();

        public void crearCompra(String dni, boolean vip) {
            if (comprasActivas.containsKey(dni))
                throw new RuntimeException("Ya tiene compra activa");
            todosLosDNIs.add(dni);
            esVip.put(dni, vip);
            comprasActivas.put(dni, new Cesta());
        }

        public void pagar(String dni) {
            if (!comprasActivas.containsKey(dni))
                throw new RuntimeException("No tiene compra activa");
            System.out.println("Pagando: " + comprasActivas.get(dni).precioTotal() + "€");
            comprasActivas.remove(dni); // Se borra al pagar
        }

        // ═══ STREAMS ═══
        // Los streams permiten operaciones funcionales sobre colecciones

        // stream().map() → transformar cada elemento
        public List<String> listaDNIs() {
            return new ArrayList<>(todosLosDNIs);
        }

        // stream().filter() → filtrar elementos que cumplen condición
        public List<String> listaVIPs() {
            return todosLosDNIs.stream()
                .filter(dni -> esVip.getOrDefault(dni, false))  // Solo VIPs
                .collect(Collectors.toList());                   // Convertir a List
        }

        // keySet() → obtener todas las claves de un Map
        public List<String> clientesActivos() {
            return new ArrayList<>(comprasActivas.keySet());
        }
    }

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ RESUMEN RÁPIDO DE MÉTODOS DE COLECCIONES                             ║
    // ╚════════════════════════════════════════════════════════════════════════╝
    /*
     * ┌──────────────────────────────────────────────────────────────────┐
     * │ MAP<K,V> (HashMap / TreeMap)                                    │
     * ├──────────────────────────────────────────────────────────────────┤
     * │ put(k, v)          → Insertar/actualizar                       │
     * │ get(k)             → Obtener valor (null si no existe)         │
     * │ getOrDefault(k, d) → Obtener valor o 'd' si no existe          │
     * │ containsKey(k)     → ¿Existe la clave?                        │
     * │ remove(k)          → Eliminar entrada                          │
     * │ keySet()           → Set<K> con todas las claves               │
     * │ values()           → Collection<V> con todos los valores       │
     * │ entrySet()         → Set<Entry<K,V>> para iterar pares         │
     * │ size(), isEmpty()  → Tamaño y vacío                            │
     * ├──────────────────────────────────────────────────────────────────┤
     * │ TreeMap  → claves ORDENADAS (natural o Comparator)             │
     * │ HashMap  → SIN orden, más rápido                               │
     * └──────────────────────────────────────────────────────────────────┘
     * 
     * ┌──────────────────────────────────────────────────────────────────┐
     * │ SET<T> (HashSet)                                                │
     * ├──────────────────────────────────────────────────────────────────┤
     * │ add(e)         → Añadir (no duplicados)                        │
     * │ contains(e)    → ¿Existe?                                      │
     * │ remove(e)      → Eliminar                                      │
     * │ size()         → Tamaño                                        │
     * │ iterator()     → Para recorrer                                 │
     * └──────────────────────────────────────────────────────────────────┘
     * 
     * ┌──────────────────────────────────────────────────────────────────┐
     * │ LIST<T> (ArrayList)                                             │
     * ├──────────────────────────────────────────────────────────────────┤
     * │ add(e)         → Añadir al final                               │
     * │ get(i)         → Obtener por índice                            │
     * │ remove(i)      → Eliminar por índice                           │
     * │ size()         → Tamaño                                        │
     * │ subList(a, b)  → Sublista [a, b)                               │
     * │ clear()        → Vaciar                                        │
     * └──────────────────────────────────────────────────────────────────┘
     * 
     * ┌──────────────────────────────────────────────────────────────────┐
     * │ STREAMS (Java 8+)                                               │
     * ├──────────────────────────────────────────────────────────────────┤
     * │ .stream()                  → Crear stream                      │
     * │ .filter(x -> condición)    → Filtrar                           │
     * │ .map(x -> transformación)  → Transformar                       │
     * │ .collect(Collectors.toList()) → Convertir a List               │
     * │ .forEach(System.out::println) → Ejecutar acción                │
     * └──────────────────────────────────────────────────────────────────┘
     */

    // ═══════════════════════════════════════════════════════════════════════
    // MAIN
    // ═══════════════════════════════════════════════════════════════════════

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════╗");
        System.out.println("║  TEMA 2: COLECCIONES, GENÉRICOS, DFS          ║");
        System.out.println("╚════════════════════════════════════════════════╝\n");

        // --- Grafo genérico ---
        System.out.println("═══ GRAFO DE ASIGNATURAS ═══");
        Grafo<Asignatura> grafo = new Grafo<>();
        Asignatura prog1 = new Asignatura("PRG1", "Programación I", 1);
        Asignatura prog2 = new Asignatura("PRG2", "Programación II", 2);
        Asignatura poo   = new Asignatura("POO", "POO", 2);
        Asignatura so    = new Asignatura("SO", "Sistemas Operativos", 3);
        Asignatura sd    = new Asignatura("SD", "Sistemas Distribuidos", 4);

        grafo.nuevoNodo(prog1); grafo.nuevoNodo(prog2);
        grafo.nuevoNodo(poo);   grafo.nuevoNodo(so);
        grafo.nuevoNodo(sd);

        grafo.nuevaArista(prog1, prog2);
        grafo.nuevaArista(prog2, poo);
        grafo.nuevaArista(poo, so);
        grafo.nuevaArista(so, sd);

        grafo.mostrarGrafo();

        System.out.println("\nPrerrequisitos de SD:");
        encontrarPrerrequisitos(grafo, sd).forEach(a -> System.out.println("  " + a));

        // --- Cesta con TreeMap ---
        System.out.println("\n═══ CESTA (TreeMap) ═══");
        Cesta cesta = new Cesta();
        cesta.addProducto("P001", "Portátil", 999.99, 1);
        cesta.addProducto("P002", "Ratón", 19.99, 2);
        cesta.addProducto("P003", "Monitor", 249.99, 1);
        System.out.println(cesta);

        // --- Streams ---
        System.out.println("\n═══ PLATAFORMA (Streams) ═══");
        Plataforma plat = new Plataforma();
        plat.crearCompra("111A", false);
        plat.crearCompra("222B", true);
        plat.crearCompra("333C", true);
        System.out.println("VIPs: " + plat.listaVIPs());
        System.out.println("Activos: " + plat.clientesActivos());
    }
}
