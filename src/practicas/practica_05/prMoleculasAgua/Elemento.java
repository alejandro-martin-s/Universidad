package practicas.practica_05.prMoleculasAgua;

/**
 * Enumeración que representa los tipos de elementos químicos
 * que pueden formar una molécula de agua.
 */
public enum Elemento {
    /**
     * Átomo de Hidrógeno (H).
     * Se necesitan 2 para formar una molécula de agua.
     */
    HIDROGENO("H"),
    
    /**
     * Átomo de Oxígeno (O).
     * Se necesita 1 para formar una molécula de agua.
     */
    OXIGENO("O");
    
    private final String simbolo;
    
    Elemento(String simbolo) {
        this.simbolo = simbolo;
    }
    
    public String getSimbolo() {
        return simbolo;
    }
}
