package practicas.practica_05.prMoleculasAgua;

import java.util.Random;

import static practicas.hebras.Hebras.thread;

/**
 * Clase principal de la simulación de Moléculas de Agua SIN GUI.
 * Versión de consola para probar la sincronización.
 * 
 * Simula la formación de moléculas H2O:
 * - Los átomos de hidrógeno (H) y oxígeno (O) aparecen aleatoriamente
 * - Cada átomo intenta combinarse llamando a hListo() o oListo()
 * - Cuando hay 2H y 1O disponibles, se forma una molécula
 */
public class Principal {
    
    // Configuración
    private static final int NUM_HIDROGENOS = 10;
    private static final int NUM_OXIGENOS = 5;
    
    public static void main(String[] args) {
        System.out.println("================================================================================");
        System.out.println("        SIMULACIÓN DE FORMACIÓN DE MOLÉCULAS DE AGUA (H₂O)");
        System.out.println("                        VERSIÓN SIN GUI");
        System.out.println("================================================================================");
        System.out.println("Configuración: " + NUM_HIDROGENOS + " Hidrógenos, " + NUM_OXIGENOS + " Oxígenos");
        System.out.println("Moléculas posibles: " + Math.min(NUM_HIDROGENOS / 2, NUM_OXIGENOS));
        System.out.println("================================================================================\n");
        
        // Crear el gestor de agua
        GestorAgua gestor = new GestorAgua();
        
        Random random = new Random();
        
        // Crear átomos de hidrógeno
        for (int i = 0; i < NUM_HIDROGENOS; i++) {
            final Atomo hidrogeno = new Atomo(i, Elemento.HIDROGENO);
            
            thread(() -> {
                try {
                    // Espera aleatoria antes de intentar combinarse
                    Thread.sleep(200 + random.nextInt(1500));
                    gestor.hListo(hidrogeno);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }
        
        // Crear átomos de oxígeno
        for (int i = 0; i < NUM_OXIGENOS; i++) {
            final Atomo oxigeno = new Atomo(i, Elemento.OXIGENO);
            
            thread(() -> {
                try {
                    // Espera aleatoria antes de intentar combinarse
                    Thread.sleep(300 + random.nextInt(2000));
                    gestor.oListo(oxigeno);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }
        
        // Esperar un tiempo para ver los resultados
        try {
            Thread.sleep(10000);
            System.out.println("\n================================================================================");
            System.out.println("RESULTADO FINAL: " + gestor.getMoleculasFormadas() + " moléculas de agua formadas");
            System.out.println("================================================================================");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
