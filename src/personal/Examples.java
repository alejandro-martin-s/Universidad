package personal;

import java.util.*;

public class Examples {
    public static void main(String[] args) {
        System.out.println("=== EJEMPLOS DE BUCLES FOR-EACH ===");
        
        // 1) Foreach con array de enteros
        System.out.println("\n1. FOREACH CON ARRAY DE ENTEROS:");
        int[] notas = {8, 9, 7, 10, 6};
        System.out.println("Notas del estudiante:");
        double suma = 0;
        for (int nota : notas) {
            System.out.printf("  📊 Nota: %d\n", nota);
            suma += nota;
        }
        System.out.printf("  📈 Promedio: %.2f\n", suma / notas.length);

        // 2) Foreach con List<String>
        System.out.println("\n2. FOREACH CON LISTA DE STRINGS:");
        List<String> materias = new ArrayList<>();
        materias.add("Programación");
        materias.add("Algoritmos");
        materias.add("Bases de Datos");
        materias.add("Sistemas Distribuidos");

        System.out.println("Materias del semestre:");
        int contador = 1;
        for (String materia : materias) {
            System.out.printf("  %d. %s\n", contador++, materia);
        }

        // 3) Foreach con caracteres de un String
        System.out.println("\n3. FOREACH CON CARACTERES:");
        String mensaje = "Java es genial!";
        System.out.println("Análisis de caracteres en: '" + mensaje + "'");
        int vocales = 0, consonantes = 0, espacios = 0, otros = 0;
        
        for (char c : mensaje.toCharArray()) {
            if (Character.isLetter(c)) {
                if ("aeiouAEIOU".indexOf(c) >= 0) {
                    vocales++;
                } else {
                    consonantes++;
                }
            } else if (Character.isWhitespace(c)) {
                espacios++;
            } else {
                otros++;
            }
        }
        
        System.out.printf("  🔤 Vocales: %d, Consonantes: %d\n", vocales, consonantes);
        System.out.printf("  ⭐ Espacios: %d, Otros: %d\n", espacios, otros);

        // 4) Foreach con palabras (split)
        System.out.println("\n4. FOREACH CON PALABRAS:");
        String frase = "Java es un lenguaje de programación potente";
        System.out.println("Análisis de palabras en: '" + frase + "'");
        String[] palabras = frase.split("\\s+");
        
        for (String palabra : palabras) {
            System.out.printf("  📝 '%s' (longitud: %d)\n", palabra, palabra.length());
        }

        // 5) Uso de una clase Asignatura con campos private, constructores, etc.
        List<Asignatura> asignaturas = new ArrayList<>();
        asignaturas.add(new Asignatura("Programación I", 6));
        asignaturas.add(new Asignatura("Estructuras de Datos", 5));
        asignaturas.add(new Asignatura("Sistemas Operativos", 4));

        System.out.println("\nAsignaturas (recorriendo objetos con foreach):");
        for (Asignatura a : asignaturas) {
            // usamos los getters y el método toString para mostrar información
            System.out.println("  " + a);
        }

        // 6) Foreach modificando comportamiento local (no se puede reasignar variable de foreach)
        System.out.println("\nMostrar nombres en mayúsculas (no modifica la lista original):");
        for (Asignatura a : asignaturas) {
            String nombreMayus = a.getNombre().toUpperCase();
            System.out.println("  " + nombreMayus + " (" + a.getCreditos() + " créditos)");
        }
    }
}

// Clase con campos private, constructores, getters y toString
class Asignatura {
    private String nombre;
    private int creditos;

    // Constructor
    public Asignatura(String nombre, int creditos) {
        this.nombre = nombre;
        this.creditos = creditos;
    }

    // Getters (no se expone directamente el acceso a los campos)
    public String getNombre() {
        return nombre;
    }

    public int getCreditos() {
        return creditos;
    }

    // Setter (opcional)
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }

    @Override
    public String toString() {
        return nombre + " - " + creditos + " créditos";
    }
}