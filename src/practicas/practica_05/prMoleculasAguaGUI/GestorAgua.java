package practicas.practica_05.prMoleculasAguaGUI;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

import static practicas.hebras.Hebras.log;

/**
 * Clase GestorAgua que gestiona la sincronización de átomos para formar H2O.
 * 
 * Reglas de sincronización:
 * - Se necesitan exactamente 2 átomos de Hidrógeno y 1 de Oxígeno.
 * - Los átomos se encolan por orden de llegada.
 * - Cuando hay suficientes átomos (2H, 1O), se forma una molécula con los más antiguos.
 */
public class GestorAgua {
    private final PanelEstado panel;
    
    // Colas de espera para los átomos
    private final List<Atomo> colaHidrogenos = new ArrayList<>();
    private final List<Atomo> colaOxigenos = new ArrayList<>();
    
    // Contador de moléculas formadas (para el log)
    private int moleculasFormadas = 0;
    
    /**
     * Constructor del gestor.
     * @param panel Panel de la GUI para actualizaciones visuales
     */
    public GestorAgua(PanelEstado panel) {
        this.panel = panel;
    }
    
    /**
     * Método llamado por un átomo de Hidrógeno cuando quiere formar una molécula.
     * 
     * @param h Átomo de hidrógeno que quiere combinarse
     * @throws InterruptedException Si el hilo es interrumpido
     */
    public synchronized void hListo(Atomo h) throws InterruptedException {
        log("Hidrógeno " + h.getId() + " quiere formar una molécula de agua");
        
        // Añadir a la cola y actualizar GUI
        colaHidrogenos.add(h);
        SwingUtilities.invokeLater(() -> panel.esperaHidrogeno(h));
        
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
        
        // Añadir a la cola y actualizar GUI
        colaOxigenos.add(o);
        SwingUtilities.invokeLater(() -> panel.esperaOxigeno(o));
        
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
            log("¡Molécula #" + moleculasFormadas + " formada! " + 
                h1 + " + " + h2 + " + " + o + " = H2O");
            
            // Actualizar la GUI
            SwingUtilities.invokeLater(() -> panel.formarMolecula(h1, h2, o));
            
            // Despertar a todos para que verifiquen si han sido removidos de la cola
            notifyAll();
        }
    }
    
    /**
     * Reinicia el estado del gestor para una nueva simulación.
     */
    public synchronized void reiniciar() {
        colaHidrogenos.clear();
        colaOxigenos.clear();
        moleculasFormadas = 0;
        notifyAll();
    }
    
    /**
     * Obtiene el número de moléculas formadas.
     * @return Contador de moléculas
     */
    public int getMoleculasFormadas() {
        return moleculasFormadas;
    }
}
