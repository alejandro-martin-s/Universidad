package personal;

import java.util.*;

public class Arrays {
    public static void main(String[] args) {
        System.out.println("=== EJEMPLOS DE ARRAYS Y COLECCIONES ===");
        
        // 1. Arrays primitivos
        System.out.println("\n1. ARRAYS PRIMITIVOS:");
        int[] nums = {5, 1, 4, 2, 3};
        System.out.println("Array original: " + java.util.Arrays.toString(nums));

        // Ordenar y buscar
        java.util.Arrays.sort(nums);
        System.out.println("Array ordenado: " + java.util.Arrays.toString(nums));
        int indice = java.util.Arrays.binarySearch(nums, 4);
        System.out.println("Índice del número 4: " + indice);

        // Copia y comparación
        int[] copia = java.util.Arrays.copyOf(nums, nums.length);
        System.out.println("Copia del array: " + java.util.Arrays.toString(copia));
        System.out.println("¿Son iguales? " + java.util.Arrays.equals(nums, copia));

        // 2. Matrices bidimensionales
        System.out.println("\n2. MATRICES BIDIMENSIONALES:");
        int[][] matriz = { {1,2,3}, {4,5,6}, {7,8,9} };
        System.out.println("Matriz completa: " + java.util.Arrays.deepToString(matriz));
        System.out.println("Elemento [1][2]: " + matriz[1][2]);
        
        // Recorrer matriz
        System.out.println("Recorriendo matriz:");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }

        // 3. Strings y StringBuilder
        System.out.println("\n3. STRINGS Y STRINGBUILDER:");
        String texto = "Hola Mundo Java";
        System.out.println("Texto original: " + texto);
        String[] palabras = texto.split(" ");
        System.out.println("Palabras: " + java.util.Arrays.toString(palabras));
        
        StringBuilder sb = new StringBuilder();
        sb.append("Java").append(" es").append(" genial!");
        System.out.println("StringBuilder: " + sb.toString());

        // 4. ArrayList
        System.out.println("\n4. ARRAYLIST:");
        ArrayList<Integer> lista = new ArrayList<>();
        lista.add(10); lista.add(5); lista.add(20); lista.add(1);
        System.out.println("ArrayList original: " + lista);
        Collections.sort(lista);
        System.out.println("ArrayList ordenado: " + lista);
        System.out.println("¿Contiene 5? " + lista.contains(5));
        System.out.println("Tamaño: " + lista.size());

        // 5. LinkedList como Queue
        System.out.println("\n5. LINKEDLIST COMO COLA:");
        LinkedList<String> cola = new LinkedList<>();
        cola.addLast("primero");
        cola.addLast("segundo"); 
        cola.addLast("tercero");
        System.out.println("Cola completa: " + cola);
        System.out.println("Primer elemento: " + cola.peekFirst());
        System.out.println("Elemento removido: " + cola.removeFirst());
        System.out.println("Cola después de remover: " + cola);

        // 6. HashSet - eliminar duplicados
        System.out.println("\n6. HASHSET - ELIMINAR DUPLICADOS:");
        Integer[] numerosConDuplicados = {1, 2, 3, 2, 4, 1, 5};
        HashSet<Integer> conjunto = new HashSet<>(java.util.Arrays.asList(numerosConDuplicados));
        System.out.println("Array con duplicados: " + java.util.Arrays.toString(numerosConDuplicados));
        System.out.println("Set sin duplicados: " + conjunto);
    }
}