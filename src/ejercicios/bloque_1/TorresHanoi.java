package ejercicios.bloque_1;

/**
 * Implementación del problema de las Torres de Hanoi
 * usando recursión.
 */
public class TorresHanoi {
    
    private static int contadorMovimientos = 0;

    /**
     * Resuelve el problema de las Torres de Hanoi
     * @param n número de discos
     * @param origen varilla de origen (ej: 'A')
     * @param destino varilla de destino (ej: 'B')
     * @param auxiliar varilla auxiliar (ej: 'C')
     */
    public static void hanoi(int n, char origen, char destino, char auxiliar) {
        if (n <= 0) {
            return; // Caso base: no hay discos que mover
        }
        
        if (n == 1) {
            // Caso base: mover un solo disco
            contadorMovimientos++;
            System.out.printf("Movimiento %d: Mueve un disco de la varilla %c a la varilla %c\n", 
                             contadorMovimientos, origen, destino);
        } else {
            // Paso 1: Mover n-1 discos de origen a auxiliar (usando destino como auxiliar)
            hanoi(n - 1, origen, auxiliar, destino);
            
            // Paso 2: Mover el disco más grande de origen a destino
            contadorMovimientos++;
            System.out.printf("Movimiento %d: Mueve un disco de la varilla %c a la varilla %c\n", 
                             contadorMovimientos, origen, destino);
            
            // Paso 3: Mover n-1 discos de auxiliar a destino (usando origen como auxiliar)
            hanoi(n - 1, auxiliar, destino, origen);
        }
    }

    /**
     * Versión que solo cuenta movimientos sin imprimir
     * @param n número de discos
     * @return número total de movimientos necesarios
     */
    public static int contarMovimientos(int n) {
        if (n <= 0) return 0;
        if (n == 1) return 1;
        return 2 * contarMovimientos(n - 1) + 1;
    }

    /**
     * Calcula matemáticamente el número de movimientos: 2^n - 1
     * @param n número de discos
     * @return número teórico de movimientos
     */
    public static long movimientosMatematicos(int n) {
        if (n <= 0) return 0;
        return (1L << n) - 1; // 2^n - 1
    }

    /**
     * Resetea el contador de movimientos
     */
    public static void resetearContador() {
        contadorMovimientos = 0;
    }

    /**
     * Versión silenciosa que solo cuenta
     * @param n número de discos
     * @param origen varilla de origen
     * @param destino varilla de destino
     * @param auxiliar varilla auxiliar
     * @return número de movimientos realizados
     */
    public static int hanoiSilencioso(int n, char origen, char destino, char auxiliar) {
        if (n <= 0) return 0;
        if (n == 1) return 1;
        
        int movimientos = 0;
        movimientos += hanoiSilencioso(n - 1, origen, auxiliar, destino);
        movimientos += 1; // Mover el disco grande
        movimientos += hanoiSilencioso(n - 1, auxiliar, destino, origen);
        
        return movimientos;
    }

    /**
     * Muestra el estado inicial teórico de las varillas
     * @param n número de discos
     * @param origen varilla inicial
     */
    private static void mostrarEstadoInicial(int n, char origen) {
        System.out.printf("Estado inicial - Varilla %c tiene %d disco(s):\n", origen, n);
        for (int i = 1; i <= n; i++) {
            System.out.printf("  Disco %d (diámetro %d)\n", i, i);
        }
        System.out.println("Restricciones:");
        System.out.println("  - Solo se puede mover el disco superior de cada varilla");
        System.out.println("  - Un disco no puede colocarse sobre otro de menor diámetro");
        System.out.println();
    }

    /**
     * Demuestra la solución paso a paso
     * @param n número de discos
     */
    public static void resolverCompleto(int n) {
        System.out.printf("=== TORRES DE HANOI CON %d DISCO(S) ===\n", n);
        mostrarEstadoInicial(n, 'A');
        
        long movimientosEsperados = movimientosMatematicos(n);
        System.out.printf("Movimientos necesarios: %d (fórmula: 2^%d - 1)\n\n", 
                         movimientosEsperados, n);
        
        System.out.println("SOLUCIÓN PASO A PASO:");
        resetearContador();
        hanoi(n, 'A', 'B', 'C');
        
        System.out.printf("\n✅ Completado en %d movimientos\n", contadorMovimientos);
        
        if (contadorMovimientos == movimientosEsperados) {
            System.out.println("✅ Número de movimientos correcto");
        } else {
            System.out.println("❌ Error: número de movimientos incorrecto");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== PROBLEMA DE LAS TORRES DE HANOI ===");
        
        // Resolver ejemplos pequeños paso a paso
        for (int discos = 1; discos <= 3; discos++) {
            resolverCompleto(discos);
            System.out.println("\n" + "=".repeat(50) + "\n");
        }

        // Para números más grandes, solo mostrar estadísticas
        System.out.println("=== ANÁLISIS PARA NÚMEROS MAYORES ===");
        int[] discosGrandes = {4, 5, 10, 20, 30};
        
        for (int n : discosGrandes) {
            long movimientos = movimientosMatematicos(n);
            double tiempoSegundos = movimientos / 1000000000.0; // Asumiendo 1 mov/nanosegundo
            double tiempoAños = tiempoSegundos / (365.25 * 24 * 3600);
            
            System.out.printf("Para %d discos: %,d movimientos", n, movimientos);
            
            if (n >= 30) {
                System.out.printf(" (≈ %.1e años a 1 mov/segundo)", tiempoAños * 1e9);
            }
            System.out.println();
        }

        System.out.println("\n=== VERIFICACIÓN DE ALGORITMOS ===");
        
        // Verificar que el algoritmo recursivo y la fórmula coinciden
        for (int i = 1; i <= 10; i++) {
            int recursivo = hanoiSilencioso(i, 'A', 'B', 'C');
            long matematico = movimientosMatematicos(i);
            String estado = (recursivo == matematico) ? "✅" : "❌";
            
            System.out.printf("%s %d discos: recursivo=%d, fórmula=%d\n", 
                             estado, i, recursivo, matematico);
        }

        System.out.println("\n=== CURIOSIDADES ===");
        System.out.println("• La leyenda dice que hay monjes moviendo 64 discos de oro");
        System.out.println("• Cuando terminen, el mundo acabará");
        long mov64 = movimientosMatematicos(64);
        double años64 = mov64 / (365.25 * 24 * 3600); // 1 movimiento por segundo
        System.out.printf("• Con 64 discos: %,d movimientos (≈ %.1e años)\n", mov64, años64);
        System.out.println("• ¡El universo tiene solo ~13.8 mil millones de años!");
    }
}