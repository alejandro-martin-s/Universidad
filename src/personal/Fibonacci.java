package personal;

public class Fibonacci {
    // Versión iterativa - Eficiente O(n)
    public static int fibonacciIter(int n) {
        if (n <= 0) return 0;
        if (n == 1) return 1;
        
        int a = 0, b = 1;
        for (int i = 2; i <= n; i++) {
            int temp = a + b;
            a = b;
            b = temp;
        }
        return b;
    }

    // Versión recursiva - Ineficiente O(2^n)
    public static int fibonacciRec(int n) {
        if (n <= 0) return 0;
        if (n == 1) return 1;
        return fibonacciRec(n - 1) + fibonacciRec(n - 2);
    }
    
    // Versión recursiva optimizada con memoización O(n)
    public static int fibonacciMemo(int n) {
        if (n <= 0) return 0;
        return fibonacciMemoHelper(n, new int[n + 1]);
    }
    
    private static int fibonacciMemoHelper(int n, int[] memo) {
        if (n <= 1) return n;
        if (memo[n] != 0) return memo[n];
        
        memo[n] = fibonacciMemoHelper(n - 1, memo) + fibonacciMemoHelper(n - 2, memo);
        return memo[n];
    }

    public static void main(String[] args) {
        System.out.println("=== SECUENCIA DE FIBONACCI ===");
        
        // Mostrar los primeros números
        System.out.println("\nPrimeros 15 números de Fibonacci:");
        for (int i = 0; i < 15; i++) {
            System.out.printf("F(%d) = %d\n", i, fibonacciIter(i));
        }
        
        // Comparación de métodos
        int n = 10;
        System.out.println("\nComparación para F(" + n + "):");
        System.out.println("Iterativo: " + fibonacciIter(n));
        System.out.println("Recursivo: " + fibonacciRec(n));
        System.out.println("Memoización: " + fibonacciMemo(n));
        
        // Prueba con número más grande (solo versiones eficientes)
        n = 40;
        System.out.println("\nPara F(" + n + ") (solo métodos eficientes):");
        System.out.println("Iterativo: " + fibonacciIter(n));
        System.out.println("Memoización: " + fibonacciMemo(n));
    }
}