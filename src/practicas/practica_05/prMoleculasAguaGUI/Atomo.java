package practicas.practica_05.prMoleculasAguaGUI;

/**
 * Clase inmutable que representa un átomo individual.
 * Cada átomo tiene un identificador único y un tipo de elemento.
 * 
 * Inmutabilidad garantizada:
 * - Campos final
 * - Sin setters
 * - Clase podría ser record en Java 16+
 */
public final class Atomo {
    private final int id;
    private final Elemento elemento;
    
    /**
     * Constructor del átomo.
     * @param id Identificador único del átomo
     * @param elemento Tipo de elemento (HIDROGENO u OXIGENO)
     */
    public Atomo(int id, Elemento elemento) {
        this.id = id;
        this.elemento = elemento;
    }
    
    /**
     * Obtiene el identificador del átomo.
     * @return ID del átomo
     */
    public int getId() {
        return id;
    }
    
    /**
     * Obtiene el tipo de elemento del átomo.
     * @return Elemento (HIDROGENO u OXIGENO)
     */
    public Elemento getElemento() {
        return elemento;
    }
    
    /**
     * Verifica si el átomo es de hidrógeno.
     * @return true si es hidrógeno, false si es oxígeno
     */
    public boolean esHidrogeno() {
        return elemento == Elemento.HIDROGENO;
    }
    
    /**
     * Verifica si el átomo es de oxígeno.
     * @return true si es oxígeno, false si es hidrógeno
     */
    public boolean esOxigeno() {
        return elemento == Elemento.OXIGENO;
    }
    
    /**
     * Representación textual del átomo.
     * @return String con formato "H1" o "O2"
     */
    @Override
    public String toString() {
        return elemento.getSimbolo() + id;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Atomo atomo = (Atomo) obj;
        return id == atomo.id && elemento == atomo.elemento;
    }
    
    @Override
    public int hashCode() {
        return 31 * id + elemento.hashCode();
    }
}
