package personal;

import java.util.Arrays;
import java.util.Random;

public class Introduction01 {

    public static void main(String[] args) {
        System.out.println("=== EJERCICIOS INTRODUCTORIOS DE JAVA ===\n");

        // 1. Pruebas de divisores
        int numero = 12;
        System.out.println("1. CALCULAR DIVISORES DE " + numero);
        System.out.println("   Versión iterativa: " + contarDivisoresIterativo(numero));
        System.out.println("   Versión recursiva: " + contarDivisoresRecursivo(numero, 1));

        // 2. Número con más divisores
        int n = 20;
        System.out.println("\n2. NÚMERO CON MÁS DIVISORES HASTA " + n);
        System.out.println("   Versión iterativa: " + numeroConMasDivisoresIterativo(n));
        System.out.println("   Versión recursiva: " + numeroConMasDivisoresRecursivo(n));

        // 3. Arrays iguales
        int[] array1 = {1, 2, 3, 4, 5};
        int[] array2 = {1, 2, 3, 4, 5};
        int[] array3 = {1, 2, 3, 4, 6};
        System.out.println("\n3. COMPROBAR ARRAYS IGUALES");
        System.out.println("   Array1: " + Arrays.toString(array1));
        System.out.println("   Array2: " + Arrays.toString(array2));
        System.out.println("   Array3: " + Arrays.toString(array3));
        System.out.println("   Array1 == Array2 (iterativo): " + arraysIgualesIterativo(array1, array2));
        System.out.println("   Array1 == Array2 (recursivo): " + arraysIgualesRecursivo(array1, array2, 0));
        System.out.println("   Array1 == Array3 (iterativo): " + arraysIgualesIterativo(array1, array3));
        System.out.println("   Array1 == Array3 (recursivo): " + arraysIgualesRecursivo(array1, array3, 0));

        // 4. Invertir array
        int[] arrayOriginal = generarArrayAleatorio(8);
        System.out.println("\n4. INVERTIR ARRAY");
        System.out.println("   Array original: " + Arrays.toString(arrayOriginal));

        int[] arrayParaIterativo = arrayOriginal.clone();
        invertirArrayIterativo(arrayParaIterativo);
        System.out.println("   Invertido (iterativo): " + Arrays.toString(arrayParaIterativo));

        int[] arrayParaRecursivo = arrayOriginal.clone();
        invertirArrayRecursivo(arrayParaRecursivo, 0, arrayParaRecursivo.length - 1);
        System.out.println("   Invertido (recursivo): " + Arrays.toString(arrayParaRecursivo));

        // 5. Arrays circulares
        int[] circular1 = {1, 2, 3, 4, 5};
        int[] circular2 = {3, 4, 5, 1, 2};
        int[] circular3 = {1, 2, 3, 5, 4};
        System.out.println("\n5. ARRAYS CIRCULARES");
        System.out.println("   Array1: " + Arrays.toString(circular1));
        System.out.println("   Array2: " + Arrays.toString(circular2));
        System.out.println("   Array3: " + Arrays.toString(circular3));
        String str1 = "abcdef";
        String str2 = "defabc";
        String str3 = "abcfed";

        System.out.println("\n5. ARRAYS/STRINGS CIRCULARES");
        System.out.println("Arrays circulares 1 y 2 (iterativo): " + sonCircularesIterativo(circular1, circular2));
        System.out.println("Arrays circulares 1 y 2 (recursivo): " + sonCircularesRecursivo(circular1, circular2));
        System.out.println("Arrays circulares 1 y 3 (iterativo): " + sonCircularesIterativo(circular1, circular3));
        System.out.println("Arrays circulares 1 y 3 (recursivo): " + sonCircularesRecursivo(circular1, circular3));
        System.out.println("Strings circulares 1 y 2 (iterativo): " + stringsCircularesIterativo(str1, str2));
        System.out.println("Strings circulares 1 y 2 (recursivo): " + stringsCircularesRecursivo(str1, str2));
        System.out.println("Strings circulares 1 y 3 (iterativo): " + stringsCircularesIterativo(str1, str3));
        System.out.println("Strings circulares 1 y 3 (recursivo): " + stringsCircularesRecursivo(str1, str3));
    }

    // ========== 1. CALCULAR DIVISORES ==========

    /**
     * Cuenta el número de divisores de un número de forma iterativa
     */
    public static int contarDivisoresIterativo(int n) {
        if (n <= 0) return 0;

        int contador = 0;
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                contador++;
            }
        }
        return contador;
    }

    /**
     * Cuenta el número de divisores de un número de forma recursiva
     */
    public static int contarDivisoresRecursivo(int n, int divisor) {
        if (divisor > n) return 0;

        int esDivisor = (n % divisor == 0) ? 1 : 0;
        return esDivisor + contarDivisoresRecursivo(n, divisor + 1);
    }

    // ========== 2. NÚMERO CON MÁS DIVISORES ==========

    /**
     * Encuentra el número menor o igual a N con el mayor número de divisores (iterativo)
     */
    public static int numeroConMasDivisoresIterativo(int n) {
        if (n <= 0) return 0;

        int maxDivisores = 0;
        int numeroConMaxDivisores = 1;

        for (int i = 1; i <= n; i++) {
            int divisores = contarDivisoresIterativo(i);
            if (divisores > maxDivisores) {
                maxDivisores = divisores;
                numeroConMaxDivisores = i;
            }
        }
        return numeroConMaxDivisores;
    }

    /**
     * Encuentra el número menor o igual a N con el mayor número de divisores (recursivo)
     */
    public static int numeroConMasDivisoresRecursivo(int n) {
        return numeroConMasDivisoresRecursivoAux(n, 1, 1, 1);
    }

    private static int numeroConMasDivisoresRecursivoAux(int n, int actual, int maxDivisores, int numeroConMaxDivisores) {
        if (actual > n) return numeroConMaxDivisores;

        int divisoresActual = contarDivisoresRecursivo(actual, 1);
        if (divisoresActual > maxDivisores) {
            return numeroConMasDivisoresRecursivoAux(n, actual + 1, divisoresActual, actual);
        } else {
            return numeroConMasDivisoresRecursivoAux(n, actual + 1, maxDivisores, numeroConMaxDivisores);
        }
    }

    // ========== 3. ARRAYS IGUALES ==========

    /**
     * Comprueba si dos arrays son iguales de forma iterativa
     */
    public static boolean arraysIgualesIterativo(int[] array1, int[] array2) {
        if (array1.length != array2.length) return false;

        for (int i = 0; i < array1.length; i++) {
            if (array1[i] != array2[i]) {
                return false;
            }
        }
        return true;
    }

    /**
     * Comprueba si dos arrays son iguales de forma recursiva
     */
    public static boolean arraysIgualesRecursivo(int[] array1, int[] array2, int indice) {
        if (array1.length != array2.length) return false;
        if (indice >= array1.length) return true;
        if (array1[indice] != array2[indice]) return false;

        return arraysIgualesRecursivo(array1, array2, indice + 1);
    }

    // ========== 4. INVERTIR ARRAY ==========

    /**
     * Genera un array aleatorio de tamaño especificado
     */
    public static int[] generarArrayAleatorio(int tamaño) {
        Random random = new Random();
        int[] array = new int[tamaño];
        for (int i = 0; i < tamaño; i++) {
            array[i] = random.nextInt(100); // números entre 0 y 99
        }
        return array;
    }

    /**
     * Invierte un array de forma iterativa (modifica el array original)
     */
    public static void invertirArrayIterativo(int[] array) {
        int n = array.length;
        for (int i = 0; i < n / 2; i++) {
            int temp = array[i];
            array[i] = array[n - 1 - i];
            array[n - 1 - i] = temp;
        }
    }

    /**
     * Invierte un array de forma recursiva (modifica el array original)
     */
    public static void invertirArrayRecursivo(int[] array, int inicio, int fin) {
        if (inicio >= fin) return;

        int temp = array[inicio];
        array[inicio] = array[fin];
        array[fin] = temp;

        invertirArrayRecursivo(array, inicio + 1, fin - 1);
    }

    // ========== 5. ARRAYS/STRINGS CIRCULARES ==========

    /**
     * Comprueba si dos arrays son rotaciones circulares uno del otro (iterativo)
     */
    public static boolean sonCircularesIterativo(int[] array1, int[] array2) {
        if (array1.length != array2.length) return false;
        if (array1.length == 0) return true;

        for (int rotacion = 0; rotacion < array1.length; rotacion++) {
            boolean sonIguales = true;
            for (int i = 0; i < array1.length; i++) {
                if (array1[i] != array2[(i + rotacion) % array2.length]) {
                    sonIguales = false;
                    break;
                }
            }
            if (sonIguales) return true;
        }
        return false;
    }

    /**
     * Comprueba si dos arrays son rotaciones circulares uno del otro (recursivo)
     */
    public static boolean sonCircularesRecursivo(int[] array1, int[] array2) {
        if (array1.length != array2.length) return false;
        if (array1.length == 0) return true;

        return sonCircularesRecursivoAux(array1, array2, 0);
    }

    private static boolean sonCircularesRecursivoAux(int[] array1, int[] array2, int rotacion) {
        if (rotacion >= array1.length) return false;

        if (compruebaRotacionRecursiva(array1, array2, rotacion, 0)) {
            return true;
        }

        return sonCircularesRecursivoAux(array1, array2, rotacion + 1);
    }

    private static boolean compruebaRotacionRecursiva(int[] array1, int[] array2, int rotacion, int indice) {
        if (indice >= array1.length) return true;

        if (array1[indice] != array2[(indice + rotacion) % array2.length]) {
            return false;
        }

        return compruebaRotacionRecursiva(array1, array2, rotacion, indice + 1);
    }

    /**
     * Comprueba si dos strings son rotaciones circulares uno del otro (iterativo)
     */
    public static boolean stringsCircularesIterativo(String str1, String str2) {
        if (str1.length() != str2.length()) return false;
        if (str1.length() == 0) return true;

        // Truco: concatenar str1 consigo mismo y buscar str2
        String concatenado = str1 + str1;
        return concatenado.contains(str2);
    }

    /**
     * Comprueba si dos strings son rotaciones circulares uno del otro (recursivo)
     */
    public static boolean stringsCircularesRecursivo(String str1, String str2) {
        if (str1.length() != str2.length()) return false;
        if (str1.length() == 0) return true;

        return stringsCircularesRecursivoAux(str1, str2, 0);
    }

    private static boolean stringsCircularesRecursivoAux(String str1, String str2, int rotacion) {
        if (rotacion >= str1.length()) return false;

        if (compruebaRotacionStringRecursiva(str1, str2, rotacion, 0)) {
            return true;
        }

        return stringsCircularesRecursivoAux(str1, str2, rotacion + 1);
    }

    private static boolean compruebaRotacionStringRecursiva(String str1, String str2, int rotacion, int indice) {
        if (indice >= str1.length()) return true;

        if (str1.charAt(indice) != str2.charAt((indice + rotacion) % str2.length())) {
            return false;
        }

        return compruebaRotacionStringRecursiva(str1, str2, rotacion, indice + 1);
    }
}