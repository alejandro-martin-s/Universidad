package practicas.practica_01.prCoche;

/**
 * Representa un coche con nombre y precio antes de impuestos.
 * El precio total se calcula aplicando IVA (por defecto 16%).
 */
public class Coche {
    private final String nombre;
    private final double precio;
    private static double piva = 0.16; // IVA por defecto del 16%

    public Coche(String nombre, double precio) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del coche no puede ser null o vacío");
        }
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        this.nombre = nombre.trim();
        this.precio = precio;
    }

    public static void setPiva(double piva) {
        if (piva < 0) {
            throw new IllegalArgumentException("El IVA no puede ser negativo");
        }
        Coche.piva = piva;
    }

    public double precioTotal() {
        return precio + (precio * piva);
    }

    public String nombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return nombre + " -> " + precioTotal();
    }
}