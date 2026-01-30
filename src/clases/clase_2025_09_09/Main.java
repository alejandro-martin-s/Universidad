package clases.clase_2025_09_09;

public class Main {

    // Método auxiliar para recursión de cola (privado)
    private static int auxiliar(int n, int i, int fact) {
        if (i > n) return fact;
        else return auxiliar(n, i + 1, fact * i);
    }

    // Factorial con recursión de cola
    public static int factorialRecCola(int n) {
        if (n < 0) throw new IllegalArgumentException("n debe ser >= 0");
        return auxiliar(n, 1, 1);
    }

    // Factorial recursivo tradicional
    public static int factorialRec(int n) {
        if (n < 0) throw new IllegalArgumentException("n debe ser >= 0");
        if (n <= 1) return 1; // Incluye caso base n == 0
        else return n * factorialRec(n - 1);
    }

    // Factorial iterativo
    public static int factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("n debe ser >= 0");
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    public static void main(String[] args) {
        System.out.println("=== COMPARACIÓN DE MÉTODOS FACTORIAL ===");
        
        // Probar con diferentes valores
        int[] valores = {0, 1, 5, 7, 10};
        
        for (int n : valores) {
            System.out.printf("\nFactorial de %d:\n", n);
            System.out.printf("  Iterativo: %d\n", factorial(n));
            System.out.printf("  Recursivo: %d\n", factorialRec(n));
            System.out.printf("  Rec.Cola:  %d\n", factorialRecCola(n));
        }
        
        // Advertencia sobre overflow
        System.out.println("\n⚠️  NOTA: int overflow ocurre después de 12! = 479,001,600");
        System.out.println("   Para valores mayores, usar long o BigInteger");
    }
}