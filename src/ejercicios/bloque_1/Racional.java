package ejercicios.bloque_1;

/**
 * Clase Racional que representa números racionales simplificados
 * con operaciones aritméticas básicas.
 */
public class Racional {
    private int numerador;
    private int denominador;

    /**
     * Constructor principal que crea un racional simplificado
     * @param num numerador
     * @param den denominador (no puede ser 0)
     */
    public Racional(int num, int den) {
        if (den == 0) {
            throw new IllegalArgumentException("El denominador no puede ser 0");
        }
        
        // Simplificar la fracción
        int mcd = calcularMCD(Math.abs(num), Math.abs(den));
        this.numerador = num / mcd;
        this.denominador = den / mcd;
        
        // Asegurar que el denominador sea positivo
        if (this.denominador < 0) {
            this.numerador = -this.numerador;
            this.denominador = -this.denominador;
        }
    }

    /**
     * Constructor para números enteros
     * @param num entero a representar como racional
     */
    public Racional(int num) {
        this(num, 1);
    }

    /**
     * Calcula el máximo común divisor usando el algoritmo de Euclides
     */
    private int calcularMCD(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    // Getters
    public int getNumerador() {
        return numerador;
    }

    public int getDenominador() {
        return denominador;
    }

    /**
     * Suma este racional con otro
     * @param otro racional a sumar
     * @return nuevo racional resultado de la suma
     */
    public Racional suma(Racional otro) {
        int nuevoNum = this.numerador * otro.denominador + otro.numerador * this.denominador;
        int nuevoDen = this.denominador * otro.denominador;
        return new Racional(nuevoNum, nuevoDen);
    }

    /**
     * Resta otro racional de este
     * @param otro racional a restar
     * @return nuevo racional resultado de la resta
     */
    public Racional resta(Racional otro) {
        int nuevoNum = this.numerador * otro.denominador - otro.numerador * this.denominador;
        int nuevoDen = this.denominador * otro.denominador;
        return new Racional(nuevoNum, nuevoDen);
    }

    /**
     * Multiplica este racional por otro
     * @param otro racional multiplicador
     * @return nuevo racional resultado de la multiplicación
     */
    public Racional multiplica(Racional otro) {
        return new Racional(this.numerador * otro.numerador, 
                           this.denominador * otro.denominador);
    }

    /**
     * Divide este racional por otro
     * @param otro racional divisor
     * @return nuevo racional resultado de la división
     */
    public Racional divide(Racional otro) {
        if (otro.numerador == 0) {
            throw new IllegalArgumentException("No se puede dividir por cero");
        }
        return new Racional(this.numerador * otro.denominador, 
                           this.denominador * otro.numerador);
    }

    /**
     * Imprime el racional en la consola
     */
    public void imprime() {
        if (denominador == 1) {
            System.out.println(numerador);
        } else {
            System.out.println(numerador + "/" + denominador);
        }
    }

    @Override
    public String toString() {
        return denominador == 1 ? String.valueOf(numerador) : numerador + "/" + denominador;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Racional racional = (Racional) obj;
        return numerador == racional.numerador && denominador == racional.denominador;
    }

    @Override
    public int hashCode() {
        return numerador * 31 + denominador;
    }

    // Método main para pruebas
    public static void main(String[] args) {
        System.out.println("=== PRUEBAS DE LA CLASE RACIONAL ===");
        
        Racional r1 = new Racional(1, 2);  // 1/2
        Racional r2 = new Racional(1, 3);  // 1/3
        
        System.out.println("r1 = " + r1);
        System.out.println("r2 = " + r2);
        
        System.out.println("\nOperaciones:");
        System.out.println("r1 + r2 = " + r1.suma(r2));      // 5/6
        System.out.println("r1 - r2 = " + r1.resta(r2));     // 1/6
        System.out.println("r1 * r2 = " + r1.multiplica(r2)); // 1/6
        System.out.println("r1 / r2 = " + r1.divide(r2));    // 3/2
        
        // Prueba de simplificación
        Racional r3 = new Racional(6, 8);  // Se simplifica a 3/4
        System.out.println("\nSimplificación:");
        System.out.println("6/8 = " + r3);
    }
}