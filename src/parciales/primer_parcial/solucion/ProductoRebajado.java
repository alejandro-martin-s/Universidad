package parciales.primer_parcial.solucion;

public class ProductoRebajado extends Producto {
    private double descuento; // 0.2 es el 20% de descuento

    public ProductoRebajado(String nombre, String referencia, double precio, double descuento) {
        super(nombre, referencia, precio);
        this.descuento = descuento;
    }

    @Override
    public double precio() {
        return super.precio() * (1 - descuento);
    }

    @Override
    public String toString() {
        return super.toString() + " (Rebajado " + (int)(descuento * 100) + "%)";
    }
}
