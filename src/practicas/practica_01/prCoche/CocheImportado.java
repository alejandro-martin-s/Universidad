package practicas.practica_01.prCoche;

/**
 * Representa un coche importado que además del IVA tiene un impuesto de homologación.
 * El precio total se calcula como: precio + IVA + impuesto de homologación.
 */
public class CocheImportado extends Coche {
    private final double homologacion;

    public CocheImportado(String nombre, double precio, double homologacion) {
        super(nombre, precio);
        if (homologacion < 0) {
            throw new IllegalArgumentException("El impuesto de homologación no puede ser negativo");
        }
        this.homologacion = homologacion;
    }

    @Override
    public double precioTotal() {
        return super.precioTotal() + homologacion;
    }
}