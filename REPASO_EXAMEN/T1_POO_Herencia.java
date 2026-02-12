package REPASO_EXAMEN;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║  TEMA 1: PROGRAMACIÓN ORIENTADA A OBJETOS - HERENCIA - POLIMORFISMO        ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║  Conceptos: clases, herencia, polimorfismo, equals/hashCode, toString,     ║
 * ║  static, final, encapsulación, Comparable                                  ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║  Fuente: prCoche, prCuadrante, Producto/ProductoRebajado, Cliente          ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */

import java.util.Objects;
import java.util.Arrays;

public class T1_POO_Herencia {

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ SECCIÓN 1: CLASE BASE CON ATRIBUTOS, STATIC Y POLIMORFISMO          ║
    // ║ (Patrón: Coche / Producto)                                           ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    /**
     * CLASE BASE - Demuestra:
     * - Atributos privados (encapsulación)
     * - Atributo static compartido por todas las instancias
     * - final para inmutabilidad
     * - Validación en constructor
     * - toString() sobreescrito
     */
    static class Producto {
        // 'private final' → inmutable después de construcción
        private final String nombre;
        private final String referencia;  // ← Campo por el que se compara (equals/hashCode)
        private final double precio;

        // 'static' → COMPARTIDO por todas las instancias
        // Si cambias IVA, TODOS los productos se ven afectados
        private static double IVA = 0.21;

        // CONSTRUCTOR: siempre validar parámetros
        public Producto(String nombre, String referencia, double precio) {
            // Validaciones → lanzar IllegalArgumentException si datos inválidos
            if (nombre == null || nombre.trim().isEmpty())
                throw new IllegalArgumentException("Nombre no puede ser vacío");
            if (precio < 0)
                throw new IllegalArgumentException("Precio no puede ser negativo");

            this.nombre = nombre.trim();
            this.referencia = referencia;
            this.precio = precio;
        }

        // Método static → se llama con Producto.setIVA(0.18), NO con instancia
        public static void setIVA(double iva) {
            if (iva < 0) throw new IllegalArgumentException("IVA no puede ser negativo");
            Producto.IVA = iva;  // ← Nombre de clase, no 'this'
        }

        // Método que puede ser SOBREESCRITO por subclases (polimorfismo)
        public double precioTotal() {
            return precio + (precio * IVA);
        }

        public String nombre()     { return nombre; }
        public double precio()     { return precio; }
        public String referencia() { return referencia; }

        // ══════════════════════════════════════════════════════════════
        // PATRÓN equals/hashCode - ¡FUNDAMENTAL EN EXÁMENES!
        // Regla: Si dos objetos son equals(), DEBEN tener el mismo hashCode()
        // Se basan en el MISMO campo (aquí: referencia)
        // ══════════════════════════════════════════════════════════════

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;                          // Mismo objeto → true
            if (o == null || getClass() != o.getClass()) return false; // Null o clase diferente → false
            Producto producto = (Producto) o;
            return Objects.equals(referencia, producto.referencia); // Comparar campo clave
        }

        @Override
        public int hashCode() {
            return Objects.hash(referencia); // ← MISMO campo que en equals()
        }

        @Override
        public String toString() {
            return nombre + " (" + referencia + ") - " + String.format("%.2f", precioTotal()) + "€";
        }
    }

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ SECCIÓN 2: HERENCIA - CLASE HIJA CON @Override                       ║
    // ║ (Patrón: CocheImportado / ProductoRebajado)                          ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    /**
     * CLASE HIJA - Demuestra:
     * - extends → herencia
     * - super() → llamar al constructor padre
     * - @Override → sobreescribir métodos
     * - super.metodo() → reutilizar comportamiento del padre
     */
    static class ProductoRebajado extends Producto {
        private final double descuento; // 0.2 = 20% de descuento

        public ProductoRebajado(String nombre, String ref, double precio, double descuento) {
            super(nombre, ref, precio); // ← SIEMPRE llamar al constructor padre PRIMERO
            if (descuento < 0 || descuento > 1)
                throw new IllegalArgumentException("Descuento debe estar entre 0 y 1");
            this.descuento = descuento;
        }

        @Override
        public double precioTotal() {
            // Reutilizar el cálculo del padre y aplicar descuento
            return super.precioTotal() * (1 - descuento);
        }

        @Override
        public String toString() {
            return super.toString() + " (Rebajado " + (int)(descuento * 100) + "%)";
        }
        // NO necesita sobreescribir equals/hashCode → hereda los del padre
    }

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ SECCIÓN 3: POLIMORFISMO EN ACCIÓN (array de tipo padre)              ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    /**
     * POLIMORFISMO: Un array de tipo Producto puede contener ProductoRebajado.
     * Al llamar precioTotal(), Java ejecuta la versión correcta automáticamente.
     */
    static void demostrarPolimorfismo() {
        System.out.println("═══ POLIMORFISMO ═══");

        // Array de tipo PADRE → puede contener objetos HIJOS
        Producto[] catalogo = {
            new Producto("Portátil", "P001", 1000),
            new ProductoRebajado("Ratón", "P002", 25, 0.2),      // 20% descuento
            new Producto("Monitor", "P003", 150),
            new ProductoRebajado("Auriculares", "P004", 80, 0.1), // 10% descuento
        };

        // El bucle for-each llama a toString() → cada uno usa SU versión
        for (Producto p : catalogo) {
            System.out.println(p); // ← Polimorfismo: llama al toString() correcto
        }

        // Cambiar IVA → afecta a TODOS (porque IVA es static)
        System.out.println("\n--- Tras cambiar IVA a 18% ---");
        Producto.setIVA(0.18);
        for (Producto p : catalogo) {
            System.out.println(p);
        }
    }

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ SECCIÓN 4: Comparable + equals/hashCode                              ║
    // ║ (Patrón: Posicion, Asignatura, Cliente)                              ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    /**
     * Clase inmutable con:
     * - Comparable<T> → para poder ordenar objetos
     * - equals/hashCode → para usar en Set/Map
     * - Método de lógica: consecutiva()
     */
    static class Posicion implements Comparable<Posicion> {
        private final int fila;
        private final int columna;

        public Posicion(int fila, int columna) {
            this.fila = fila;
            this.columna = columna;
        }

        public int fila()    { return fila; }
        public int columna() { return columna; }

        /**
         * Dos posiciones son consecutivas si difieren en exactamente 1 unidad
         * en una sola dirección (arriba, abajo, izquierda, derecha).
         */
        public boolean consecutiva(Posicion otra) {
            if (otra == null) return false;
            int df = Math.abs(this.fila - otra.fila);
            int dc = Math.abs(this.columna - otra.columna);
            return (df + dc) == 1; // Solo un eje cambia en 1
        }

        // COMPARABLE: Ordenar por fila, y si son iguales, por columna
        // ¡IMPORTANTE para evitar deadlocks al adquirir cerrojos en orden!
        @Override
        public int compareTo(Posicion o) {
            int cmp = Integer.compare(this.fila, o.fila);
            if (cmp == 0) return Integer.compare(this.columna, o.columna);
            return cmp;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Posicion)) return false;
            Posicion p = (Posicion) o;
            return fila == p.fila && columna == p.columna;
        }

        @Override
        public int hashCode() { return Objects.hash(fila, columna); }

        @Override
        public String toString() { return "(" + fila + "," + columna + ")"; }
    }

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ SECCIÓN 5: HERENCIA CON SOBREESCRITURA DE LÓGICA                    ║
    // ║ (Patrón: Cuadrante → Laberinto / RegionMaritima)                    ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    /**
     * CLASE BASE con lógica genérica que las hijas refinan.
     * Demuestra: protected, validación de datos, herencia de lógica.
     */
    static class Cuadrante {
        protected final char[][] cuad;  // 'protected' → visible en subclases
        protected final int n;
        protected final char visitable;

        public Cuadrante(char[][] cuad, char visitable, char... validos) {
            if (cuad == null || cuad.length == 0 || cuad.length != cuad[0].length)
                throw new IllegalArgumentException("Debe ser cuadrado y no vacío");

            this.n = cuad.length;
            this.cuad = new char[n][n]; // Copia defensiva
            for (int i = 0; i < n; i++)
                System.arraycopy(cuad[i], 0, this.cuad[i], 0, n);
            this.visitable = visitable;
        }

        public boolean esSolucion(Posicion[] camino) {
            if (camino == null || camino.length == 0) return false;
            for (Posicion p : camino) {
                if (p.fila() < 0 || p.fila() >= n || p.columna() < 0 || p.columna() >= n)
                    return false;
                if (cuad[p.fila()][p.columna()] != visitable) return false;
            }
            return true;
        }
    }

    /**
     * SUBCLASE 1: Laberinto - Añade entrada y salida.
     * El camino debe empezar en entrada y terminar en salida.
     */
    static class Laberinto extends Cuadrante {
        private final Posicion entrada, salida;

        public Laberinto(char[][] cuad, Posicion entrada, Posicion salida) {
            super(cuad, ' ', '*'); // Visitable = espacio, muro = *
            this.entrada = entrada;
            this.salida = salida;
        }

        @Override
        public boolean esSolucion(Posicion[] camino) {
            if (!super.esSolucion(camino)) return false; // Primero validar con padre
            // Luego añadir restricciones propias
            return entrada.equals(camino[0]) &&
                   salida.equals(camino[camino.length - 1]);
        }
    }

    /**
     * SUBCLASE 2: RegionMaritima - El camino debe ser recto (H o V).
     */
    static class RegionMaritima extends Cuadrante {
        public RegionMaritima(char[][] cuad) {
            super(cuad, '+', '~'); // Visitable = barco(+), mar = ~
        }

        @Override
        public boolean esSolucion(Posicion[] camino) {
            if (camino == null || camino.length == 0) return false;
            // Restricción: debe ser horizontal O vertical
            boolean horizontal = true, vertical = true;
            for (int i = 1; i < camino.length; i++) {
                if (camino[i].fila() != camino[0].fila()) horizontal = false;
                if (camino[i].columna() != camino[0].columna()) vertical = false;
            }
            if (!horizontal && !vertical) return false;
            return super.esSolucion(camino); // Luego validar con padre
        }
    }

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ SECCIÓN 6: CLASE CON equals/hashCode PARA USO EN COLECCIONES        ║
    // ║ (Patrón: Cliente del parcial)                                        ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    static class Cliente {
        private final String nombre;
        private final String dni;    // ← Campo ÚNICO para equals/hashCode
        private final boolean esVip;

        // Constructor con parámetros opcionales
        public Cliente(String nombre, String dni) {
            this(nombre, dni, false); // Delegación de constructor
        }

        public Cliente(String nombre, String dni, boolean esVip) {
            this.nombre = nombre;
            this.dni = dni;
            this.esVip = esVip;
        }

        public String nombre() { return nombre; }
        public String dni()    { return dni; }
        public boolean esVip() { return esVip; }

        // equals basado en DNI: dos clientes con mismo DNI son el mismo
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Cliente c = (Cliente) o;
            return Objects.equals(dni, c.dni);
        }

        @Override
        public int hashCode() {
            return Objects.hash(dni);
        }

        @Override
        public String toString() {
            return nombre + " (" + dni + ")" + (esVip ? " [VIP]" : "");
        }
    }

    // ═══════════════════════════════════════════════════════════════════════
    // MAIN - Demostración completa
    // ═══════════════════════════════════════════════════════════════════════

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║   TEMA 1: POO, HERENCIA, POLIMORFISMO   ║");
        System.out.println("╚══════════════════════════════════════════╝\n");

        // 1. Polimorfismo
        demostrarPolimorfismo();

        // 2. Comparable
        System.out.println("\n═══ COMPARABLE ═══");
        Posicion p1 = new Posicion(2, 3);
        Posicion p2 = new Posicion(2, 4);
        Posicion p3 = new Posicion(3, 0);
        System.out.println(p1 + " consecutiva a " + p2 + "? " + p1.consecutiva(p2));
        System.out.println(p1 + " consecutiva a " + p3 + "? " + p1.consecutiva(p3));
        System.out.println(p1 + " compareTo " + p2 + " = " + p1.compareTo(p2));

        // 3. equals/hashCode con Cliente
        System.out.println("\n═══ EQUALS/HASHCODE ═══");
        Cliente c1 = new Cliente("Ana", "12345678A", true);
        Cliente c2 = new Cliente("Ana García", "12345678A"); // Mismo DNI → equals = true
        System.out.println(c1 + " equals " + c2 + "? " + c1.equals(c2));
        System.out.println("hashCode iguales? " + (c1.hashCode() == c2.hashCode()));

        // 4. Herencia con Cuadrante
        System.out.println("\n═══ HERENCIA CON LÓGICA ═══");
        char[][] mapa = {
            {' ',' ','*'},
            {'*',' ',' '},
            {'*','*',' '}
        };
        Cuadrante lab = new Laberinto(mapa, new Posicion(0,0), new Posicion(2,2));
        Posicion[] camino = {new Posicion(0,0), new Posicion(0,1), new Posicion(1,1),
                             new Posicion(1,2), new Posicion(2,2)};
        System.out.println("Camino es solución del laberinto? " + lab.esSolucion(camino));
    }
}
