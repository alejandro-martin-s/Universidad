package ejercicios.bloque_1;

/**
 * Implementaciones de la secuencia de Fibonacci
 * incluyendo versión recursiva tradicional y recursiva de cola.
 */
public class FibonacciRecursivo {

    /**
     * Versión recursiva tradicional de Fibonacci
     * @param n posición en la secuencia
     * @return n-ésimo número de Fibonacci
     */
    public static int fibonacci(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n debe ser >= 0");
        }
        if (n == 0) return 0;
        if (n == 1) return 1;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    /**
     * Versión recursiva de cola (tail recursive) de Fibonacci
     * @param n posición en la secuencia
     * @return n-ésimo número de Fibonacci
     */
    public static int fibonacciCola(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n debe ser >= 0");
        }
        return fibonacciColaAuxiliar(n, 0, 1);
    }

    /**
     * Función auxiliar para la implementación recursiva de cola
     * @param n posición restante por calcular
     * @param a valor de fibonacci(i-1)
     * @param b valor de fibonacci(i)
     * @return resultado final de fibonacci
     */
    private static int fibonacciColaAuxiliar(int n, int a, int b) {
        if (n == 0) return a;
        if (n == 1) return b;
        return fibonacciColaAuxiliar(n - 1, b, a + b);
    }

    /**
     * Versión iterativa para comparar rendimiento
     * @param n posición en la secuencia
     * @return n-ésimo número de Fibonacci
     */
    public static int fibonacciIterativo(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n debe ser >= 0");
        }
        if (n == 0) return 0;
        if (n == 1) return 1;

        int a = 0, b = 1;
        for (int i = 2; i <= n; i++) {
            int temp = a + b;
            a = b;
            b = temp;
        }
        return b;
    }

    /**
     * Genera la secuencia completa hasta la posición n
     * @param n última posición a generar
     * @return array con la secuencia de Fibonacci
     */
    public static int[] secuenciaFibonacci(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n debe ser >= 0");
        }
        
        int[] secuencia = new int[n + 1];
        for (int i = 0; i <= n; i++) {
            secuencia[i] = fibonacciIterativo(i); // Usamos iterativo por eficiencia
        }
        return secuencia;
    }

    /**
     * Mide el tiempo de ejecución de una función
     * @param n parámetro para fibonacci
     * @param metodo nombre del método para mostrar
     * @param funcion función a ejecutar
     */
    private static void medirTiempo(int n, String metodo, java.util.function.IntSupplier funcion) {
        long inicio = System.nanoTime();
        int resultado = funcion.getAsInt();
        long fin = System.nanoTime();
        double tiempoMs = (fin - inicio) / 1_000_000.0;
        System.out.printf("%s F(%d) = %d (%.2f ms)\n", metodo, n, resultado, tiempoMs);
    }

    public static void main(String[] args) {
        System.out.println("=== IMPLEMENTACIONES DE FIBONACCI ===");
        
        // Mostrar primeros números de la secuencia
        System.out.println("\nPrimeros 15 números de Fibonacci:");
        int[] secuencia = secuenciaFibonacci(14);
        for (int i = 0; i < secuencia.length; i++) {
            System.out.printf("F(%d) = %d\n", i, secuencia[i]);
        }

        System.out.println("\n=== COMPARACIÓN DE MÉTODOS ===");
        
        // Comparar métodos para números pequeños
        int[] valoresPrueba = {10, 15, 20, 25};
        
        for (int n : valoresPrueba) {
            System.out.printf("\nPara F(%d):\n", n);
            medirTiempo(n, "Iterativo:", () -> fibonacciIterativo(n));
            medirTiempo(n, "Rec. Cola:", () -> fibonacciCola(n));
            
            // Solo mostrar recursivo tradicional para números pequeños
            if (n <= 20) {
                medirTiempo(n, "Recursivo: ", () -> fibonacci(n));
            } else {
                System.out.println("Recursivo:  (omitido - muy lento para n > 20)");
            }
        }

        System.out.println("\n=== VERIFICACIÓN DE CORRECCIÓN ===");
        
        // Verificar que todos los métodos dan el mismo resultado
        boolean todosIguales = true;
        for (int i = 0; i <= 15; i++) {
            int iter = fibonacciIterativo(i);
            int cola = fibonacciCola(i);
            int rec = fibonacci(i);
            
            if (iter != cola || cola != rec) {
                System.out.printf("❌ ERROR en F(%d): iter=%d, cola=%d, rec=%d\n", 
                                i, iter, cola, rec);
                todosIguales = false;
            }
        }
        
        if (todosIguales) {
            System.out.println("✅ Todas las implementaciones producen resultados correctos");
        }

        System.out.println("\n=== ANÁLISIS DE COMPLEJIDAD ===");
        System.out.println("• Recursivo tradicional: O(2^n) - exponencial");
        System.out.println("• Recursivo de cola: O(n) - lineal");
        System.out.println("• Iterativo: O(n) - lineal");
        System.out.println("\nLa versión recursiva de cola es tan eficiente como la iterativa");
        System.out.println("pero mantiene el estilo funcional recursivo.");
    }
}