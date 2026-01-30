package personal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

class Introduction02 {

    public static void main(String[] args) {
        System.out.println("=== EJEMPLOS AVANZADOS DE JAVA ===\n");

        // 1. Números primos
        int limite = 30;
        System.out.println("1. NÚMEROS PRIMOS HASTA " + limite + ":");
        System.out.println("   Versión iterativa: " + obtenerPrimosIterativo(limite));
        System.out.println("   Versión recursiva: " + obtenerPrimosRecursivo(limite));

        // 2. Factorial
        int num = 6;
        System.out.println("\n2. FACTORIAL DE " + num + ":");
        System.out.println("   Versión iterativa: " + factorialIterativo(num));
        System.out.println("   Versión recursiva: " + factorialRecursivo(num));
        
        // Mostrar algunos factoriales
        System.out.println("   Factoriales del 1 al 10:");
        for (int i = 1; i <= 10; i++) {
            System.out.printf("     %d! = %d\n", i, factorialIterativo(i));
        }

        // 3. Fibonacci
        int posicion = 10;
        System.out.println("\n3. FIBONACCI POSICIÓN " + posicion + ":");
        System.out.println("   Versión iterativa: " + fibonacciIterativo(posicion));
        System.out.println("   Versión recursiva: " + fibonacciRecursivo(posicion));
        System.out.println("   Serie completa hasta posición " + posicion + ": " + serieFibonacci(posicion));

        // 4. Palíndromos
        String[] palabras = {"radar", "hola", "reconocer", "java", "anilina", "oso"};
        System.out.println("\n4. VERIFICAR PALÍNDROMOS:");
        for (String palabra : palabras) {
            boolean esIterativo = esPalindromoIterativo(palabra);
            boolean esRecursivo = esPalindromoRecursivo(palabra);
            String icono = esIterativo ? "✅" : "❌";
            System.out.printf("   %s '%s': iterativo=%s, recursivo=%s\n", 
                            icono, palabra, esIterativo, esRecursivo);
        }

        // 5. Búsqueda en arrays
        int[] arrayOrdenado = {1, 3, 5, 7, 9, 11, 13, 15, 17, 19};
        int objetivo = 7;
        System.out.println("\n5. BÚSQUEDA EN ARRAY ORDENADO:");
        System.out.println("   Array: " + Arrays.toString(arrayOrdenado));
        int posLineal = busquedaLineal(arrayOrdenado, objetivo);
        int posBinaria = busquedaBinaria(arrayOrdenado, objetivo, 0, arrayOrdenado.length - 1);
        System.out.printf("   Buscar %d: lineal=posición %d, binaria=posición %d\n", 
                         objetivo, posLineal, posBinaria);

        // 6. Manipulación de strings
        String frase = "Hola Mundo Java Programación";
        System.out.println("\n6. MANIPULACIÓN DE STRINGS:");
        System.out.println("   Frase original: '" + frase + "'");
        System.out.println("Contar vocales: " + contarVocales(frase));
        System.out.println("Invertir palabras: " + invertirPalabras(frase));
        System.out.println("Es anagrama con 'Java mundo hola': " + sonAnagramas(frase, "Java mundo hola"));

        // 7. Calculadora básica
        System.out.println("\n7. CALCULADORA BÁSICA");
        System.out.println("5 + 3 = " + calculadora(5, 3, '+'));
        System.out.println("8 - 2 = " + calculadora(8, 2, '-'));
        System.out.println("4 * 6 = " + calculadora(4, 6, '*'));
        System.out.println("15 / 3 = " + calculadora(15, 3, '/'));

        // 8. Validaciones
        System.out.println("\n8. VALIDACIONES");
        System.out.println("¿Es email válido 'test@email.com'? " + esEmailValido("test@email.com"));
        System.out.println("¿Es número par 8? " + esPar(8));
        System.out.println("¿Es año bisiesto 2024? " + esAnioBisiesto(2024));
    }

    // ========== 1. NÚMEROS PRIMOS ==========

    /**
     * Obtiene todos los números primos hasta un límite (iterativo)
     */
    public static ArrayList<Integer> obtenerPrimosIterativo(int limite) {
        ArrayList<Integer> primos = new ArrayList<>();
        for (int i = 2; i <= limite; i++) {
            if (esPrimoIterativo(i)) {
                primos.add(i);
            }
        }
        return primos;
    }

    /**
     * Verifica si un número es primo (iterativo)
     */
    public static boolean esPrimoIterativo(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    /**
     * Obtiene números primos de forma recursiva
     */
    public static ArrayList<Integer> obtenerPrimosRecursivo(int limite) {
        ArrayList<Integer> primos = new ArrayList<>();
        obtenerPrimosRecursivoAux(2, limite, primos);
        return primos;
    }

    private static void obtenerPrimosRecursivoAux(int actual, int limite, ArrayList<Integer> primos) {
        if (actual > limite) return;
        if (esPrimoRecursivo(actual, 2)) {
            primos.add(actual);
        }
        obtenerPrimosRecursivoAux(actual + 1, limite, primos);
    }

    /**
     * Verifica si un número es primo (recursivo)
     */
    public static boolean esPrimoRecursivo(int n, int divisor) {
        if (n < 2) return false;
        if (divisor > Math.sqrt(n)) return true;
        if (n % divisor == 0) return false;
        return esPrimoRecursivo(n, divisor + 1);
    }

    // ========== 2. FACTORIAL ==========

    /**
     * Calcula el factorial de forma iterativa
     */
    public static long factorialIterativo(int n) {
        if (n < 0) return -1; // Error
        long resultado = 1;
        for (int i = 2; i <= n; i++) {
            resultado *= i;
        }
        return resultado;
    }

    /**
     * Calcula el factorial de forma recursiva
     */
    public static long factorialRecursivo(int n) {
        if (n < 0) return -1; // Error
        if (n == 0 || n == 1) return 1;
        return n * factorialRecursivo(n - 1);
    }

    // ========== 3. FIBONACCI ==========

    /**
     * Calcula el número de Fibonacci en una posición (iterativo)
     */
    public static long fibonacciIterativo(int n) {
        if (n <= 1) return n;
        long anterior = 0, actual = 1;
        for (int i = 2; i <= n; i++) {
            long temp = anterior + actual;
            anterior = actual;
            actual = temp;
        }
        return actual;
    }

    /**
     * Calcula el número de Fibonacci en una posición (recursivo)
     */
    public static long fibonacciRecursivo(int n) {
        if (n <= 1) return n;
        return fibonacciRecursivo(n - 1) + fibonacciRecursivo(n - 2);
    }

    /**
     * Genera la serie de Fibonacci hasta una posición
     */
    public static ArrayList<Long> serieFibonacci(int n) {
        ArrayList<Long> serie = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            serie.add(fibonacciIterativo(i));
        }
        return serie;
    }

    // ========== 4. PALÍNDROMOS ==========

    /**
     * Verifica si una palabra es palíndromo (iterativo)
     */
    public static boolean esPalindromoIterativo(String str) {
        str = str.toLowerCase().replaceAll("\\s+", "");
        int izquierda = 0, derecha = str.length() - 1;

        while (izquierda < derecha) {
            if (str.charAt(izquierda) != str.charAt(derecha)) {
                return false;
            }
            izquierda++;
            derecha--;
        }
        return true;
    }

    /**
     * Verifica si una palabra es palíndromo (recursivo)
     */
    public static boolean esPalindromoRecursivo(String str) {
        str = str.toLowerCase().replaceAll("\\s+", "");
        return esPalindromoRecursivoAux(str, 0, str.length() - 1);
    }

    private static boolean esPalindromoRecursivoAux(String str, int izquierda, int derecha) {
        if (izquierda >= derecha) return true;
        if (str.charAt(izquierda) != str.charAt(derecha)) return false;
        return esPalindromoRecursivoAux(str, izquierda + 1, derecha - 1);
    }

    // ========== 5. BÚSQUEDAS ==========

    /**
     * Búsqueda lineal en array
     */
    public static int busquedaLineal(int[] array, int objetivo) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == objetivo) return i;
        }
        return -1;
    }

    /**
     * Búsqueda binaria recursiva
     */
    public static int busquedaBinaria(int[] array, int objetivo, int inicio, int fin) {
        if (inicio > fin) return -1;

        int medio = inicio + (fin - inicio) / 2;

        if (array[medio] == objetivo) return medio;
        if (array[medio] > objetivo) {
            return busquedaBinaria(array, objetivo, inicio, medio - 1);
        } else {
            return busquedaBinaria(array, objetivo, medio + 1, fin);
        }
    }

    // ========== 6. MANIPULACIÓN DE STRINGS ==========

    /**
     * Cuenta las vocales en una string
     */
    public static int contarVocales(String str) {
        int contador = 0;
        String vocales = "aeiouAEIOU";
        for (char c : str.toCharArray()) {
            if (vocales.indexOf(c) != -1) {
                contador++;
            }
        }
        return contador;
    }

    /**
     * Invierte el orden de las palabras en una frase
     */
    public static String invertirPalabras(String frase) {
        String[] palabras = frase.split(" ");
        StringBuilder resultado = new StringBuilder();
        for (int i = palabras.length - 1; i >= 0; i--) {
            resultado.append(palabras[i]);
            if (i > 0) resultado.append(" ");
        }
        return resultado.toString();
    }

    /**
     * Verifica si dos strings son anagramas
     */
    public static boolean sonAnagramas(String str1, String str2) {
        str1 = str1.toLowerCase().replaceAll("\\s+", "");
        str2 = str2.toLowerCase().replaceAll("\\s+", "");

        if (str1.length() != str2.length()) return false;

        char[] chars1 = str1.toCharArray();
        char[] chars2 = str2.toCharArray();
        Arrays.sort(chars1);
        Arrays.sort(chars2);

        return Arrays.equals(chars1, chars2);
    }

    // ========== 7. CALCULADORA ==========

    /**
     * Calculadora básica con operaciones fundamentales
     */
    public static double calculadora(double a, double b, char operacion) {
        switch (operacion) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            case '/': return b != 0 ? a / b : Double.NaN;
            default: return Double.NaN;
        }
    }

    // ========== 8. VALIDACIONES ==========

    /**
     * Valida si un email tiene formato básico correcto
     */
    public static boolean esEmailValido(String email) {
        return email.contains("@") &&
                email.contains(".") &&
                email.indexOf("@") < email.lastIndexOf(".") &&
                email.indexOf("@") > 0 &&
                email.lastIndexOf(".") < email.length() - 1;
    }

    /**
     * Verifica si un número es par
     */
    public static boolean esPar(int numero) {
        return numero % 2 == 0;
    }

    /**
     * Verifica si un año es bisiesto
     */
    public static boolean esAnioBisiesto(int anio) {
        return (anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0);
    }

    // ========== MÉTODO BONUS: MENÚ INTERACTIVO ==========

    /**
     * Menú interactivo para probar las funciones (descomenta para usar)
     */

    public static void menuInteractivo() {
        Scanner scanner = new Scanner(System.in);
        int opcion;
        
        do {
            System.out.println("\n=== MENÚ INTERACTIVO ===");
            System.out.println("1. Verificar si es primo");
            System.out.println("2. Calcular factorial");
            System.out.println("3. Verificar palíndromo");
            System.out.println("4. Calculadora");
            System.out.println("0. Salir");
            System.out.print("Selecciona una opción: ");
            
            opcion = scanner.nextInt();
            
            switch (opcion) {
                case 1:
                    System.out.print("Ingresa un número: ");
                    int num = scanner.nextInt();
                    System.out.println("¿Es primo? " + esPrimoIterativo(num));
                    break;
                case 2:
                    System.out.print("Ingresa un número: ");
                    int fact = scanner.nextInt();
                    System.out.println("Factorial: " + factorialIterativo(fact));
                    break;
                case 3:
                    System.out.print("Ingresa una palabra: ");
                    scanner.nextLine(); // Limpiar buffer
                    String palabra = scanner.nextLine();
                    System.out.println("¿Es palíndromo? " + esPalindromoIterativo(palabra));
                    break;
                case 4:
                    System.out.print("Primer número: ");
                    double a = scanner.nextDouble();
                    System.out.print("Segundo número: ");
                    double b = scanner.nextDouble();
                    System.out.print("Operación (+, -, *, /): ");
                    char op = scanner.next().charAt(0);
                    System.out.println("Resultado: " + calculadora(a, b, op));
                    break;
                case 0:
                    System.out.println("¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        } while (opcion != 0);
        
        scanner.close();
    }
}