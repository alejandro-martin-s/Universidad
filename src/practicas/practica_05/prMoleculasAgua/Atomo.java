package practicas.practica_05.prMoleculasAgua;

/**
 * Clase inmutable que representa un átomo individual.
 * Cada átomo tiene un identificador único y un tipo de elemento.
 */
public final class Atomo {
    private final int id;
    private final Elemento elemento;
    
    public Atomo(int id, Elemento elemento) {
        this.id = id;
        this.elemento = elemento;
    }
    
    public int getId() {
        return id;
    }
    
    public Elemento getElemento() {
        return elemento;
    }
    
    public boolean esHidrogeno() {
        return elemento == Elemento.HIDROGENO;
    }
    
    public boolean esOxigeno() {
        return elemento == Elemento.OXIGENO;
    }
    
    @Override
    public String toString() {
        return elemento.getSimbolo() + id;
    }
}
