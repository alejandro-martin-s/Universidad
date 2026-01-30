package practicas.practica_05.prMoleculasAgua;

import java.util.ArrayList;
import java.util.List;

import static practicas.hebras.Hebras.log;

/**
 * Clase GestorAgua que gestiona la sincronización de átomos para formar H2O.
 * Versión SIN GUI - solo salida por consola.
 * 
 * Reglas de sincronización:
 * - Se necesitan exactamente 2 átomos de Hidrógeno y 1 de Oxígeno.
 * - Los átomos se encolan por orden de llegada.
 * - Cuando hay suficientes átomos (2H, 1O), se forma una molécula con los más antiguos.
 */
public class GestorAgua {
    
    // Colas de espera para los átomos
    private final List<Atomo> colaHidrogenos = new ArrayList<>();
    private final List<Atomo> colaOxigenos = new ArrayList<>();
    
    // Contador de moléculas formadas
    private int moleculasFormadas = 0;
    
    /**
     * Método llamado por un átomo de Hidrógeno cuando quiere formar una molécula.
     * 
     * @param h Átomo de hidrógeno que quiere combinarse
     * @throws InterruptedException Si el hilo es interrumpido
     */
    public synchronized void hListo(Atomo h) throws InterruptedException {
        log("Hidrógeno " + h.getId() + " quiere formar una molécula de agua");
        
        // Añadir a la cola
        colaHidrogenos.add(h);
        
        // Intentar formar molécula
        intentarFormarMolecula();
        
        // Esperar mientras sigamos en la cola (no hemos sido seleccionados)
        while (colaHidrogenos.contains(h)) {
            wait();
        }
    }
    
    /**
     * Método llamado por un átomo de Oxígeno cuando quiere formar una molécula.
     * 
     * @param o Átomo de oxígeno que quiere combinarse
     * @throws InterruptedException Si el hilo es interrumpido
     */
    public synchronized void oListo(Atomo o) throws InterruptedException {
        log("Oxígeno " + o.getId() + " quiere formar una molécula de agua");
        
        // Añadir a la cola
        colaOxigenos.add(o);
        
        // Intentar formar molécula
        intentarFormarMolecula();
        
        // Esperar mientras sigamos en la cola (no hemos sido seleccionados)
        while (colaOxigenos.contains(o)) {
            wait();
        }
    }
    
    /**
     * Verifica si hay suficientes átomos para formar una molécula.
     * Si es así, extrae los átomos de las colas y notifica.
     */
    private void intentarFormarMolecula() {
        if (colaHidrogenos.size() >= 2 && colaOxigenos.size() >= 1) {
            // Extraer los átomos más antiguos (FIFO)
            Atomo h1 = colaHidrogenos.remove(0);
            Atomo h2 = colaHidrogenos.remove(0);
            Atomo o = colaOxigenos.remove(0);
            
            moleculasFormadas++;
            System.out.println("\n\t*** ¡MOLÉCULA #" + moleculasFormadas + " FORMADA! ***");
            System.out.println("\t    " + h1 + " + " + h2 + " + " + o + " = H2O\n");
            
            // Despertar a todos para que verifiquen si han sido removidos de la cola
            notifyAll();
        }
    }
    
    /**
     * Obtiene el número de moléculas formadas.
     */
    public int getMoleculasFormadas() {
        return moleculasFormadas;
    }
}
