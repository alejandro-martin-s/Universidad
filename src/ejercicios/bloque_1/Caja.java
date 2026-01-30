package ejercicios.bloque_1;

/**
 * Clase Caja que representa cajas con tres dimensiones
 * y permite calcular su volumen.
 */
public class Caja {
    private double alto;
    private double ancho;
    private double largo;

    /**
     * Constructor con las tres dimensiones
     * @param alto altura de la caja
     * @param ancho anchura de la caja
     * @param largo longitud de la caja
     */
    public Caja(double alto, double ancho, double largo) {
        if (alto <= 0 || ancho <= 0 || largo <= 0) {
            throw new IllegalArgumentException("Las dimensiones deben ser positivas");
        }
        this.alto = alto;
        this.ancho = ancho;
        this.largo = largo;
    }

    /**
     * Constructor para caja cúbica
     * @param lado longitud del lado del cubo
     */
    public Caja(double lado) {
        this(lado, lado, lado);
    }

    // Getters
    public double getAlto() {
        return alto;
    }

    public double getAncho() {
        return ancho;
    }

    public double getLargo() {
        return largo;
    }

    // Setters con validación
    public void setAlto(double alto) {
        if (alto <= 0) {
            throw new IllegalArgumentException("El alto debe ser positivo");
        }
        this.alto = alto;
    }

    public void setAncho(double ancho) {
        if (ancho <= 0) {
            throw new IllegalArgumentException("El ancho debe ser positivo");
        }
        this.ancho = ancho;
    }

    public void setLargo(double largo) {
        if (largo <= 0) {
            throw new IllegalArgumentException("El largo debe ser positivo");
        }
        this.largo = largo;
    }

    /**
     * Calcula el volumen de la caja
     * @return volumen (alto * ancho * largo)
     */
    public double calcularVolumen() {
        return alto * ancho * largo;
    }

    /**
     * Calcula el área superficial de la caja
     * @return área superficial total
     */
    public double calcularAreaSuperficial() {
        return 2 * (alto * ancho + ancho * largo + largo * alto);
    }

    /**
     * Verifica si esta caja puede contener otra caja
     * @param otra caja a verificar
     * @return true si puede contener la otra caja
     */
    public boolean puedeContener(Caja otra) {
        return this.alto > otra.alto && 
               this.ancho > otra.ancho && 
               this.largo > otra.largo;
    }

    /**
     * Verifica si es una caja cúbica
     * @return true si todas las dimensiones son iguales
     */
    public boolean esCubica() {
        return alto == ancho && ancho == largo;
    }

    @Override
    public String toString() {
        return String.format("Caja[alto=%.2f, ancho=%.2f, largo=%.2f, volumen=%.2f]", 
                           alto, ancho, largo, calcularVolumen());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Caja caja = (Caja) obj;
        return Double.compare(caja.alto, alto) == 0 &&
               Double.compare(caja.ancho, ancho) == 0 &&
               Double.compare(caja.largo, largo) == 0;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(alto, ancho, largo);
    }

    // Método main para pruebas
    public static void main(String[] args) {
        System.out.println("=== PRUEBAS DE LA CLASE CAJA ===");
        
        // Crear cajas
        Caja caja1 = new Caja(10, 5, 8);
        Caja caja2 = new Caja(3);  // Cubo de lado 3
        Caja caja3 = new Caja(2, 2, 2);  // Otro cubo
        
        System.out.println("Caja 1: " + caja1);
        System.out.println("Caja 2: " + caja2);
        System.out.println("Caja 3: " + caja3);
        
        System.out.println("\nVolúmenes:");
        System.out.println("Volumen caja 1: " + caja1.calcularVolumen());
        System.out.println("Volumen caja 2: " + caja2.calcularVolumen());
        
        System.out.println("\nÁreas superficiales:");
        System.out.println("Área caja 1: " + caja1.calcularAreaSuperficial());
        System.out.println("Área caja 2: " + caja2.calcularAreaSuperficial());
        
        System.out.println("\nVerificaciones:");
        System.out.println("¿Caja 1 puede contener caja 2? " + caja1.puedeContener(caja2));
        System.out.println("¿Caja 2 es cúbica? " + caja2.esCubica());
        System.out.println("¿Caja 2 y caja 3 son iguales? " + caja2.equals(caja3));
    }
}