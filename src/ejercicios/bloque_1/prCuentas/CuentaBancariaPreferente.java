package ejercicios.bloque_1.prCuentas;

/**
 * Clase que extiende CuentaBancaria permitiendo saldo negativo hasta un límite de descubierto.
 * @author Primera Práctica
 * @version 1.0
 */
public class CuentaBancariaPreferente extends CuentaBancaria {
    private double descubiertoMaximo;

    /**
     * Constructor con descubierto por defecto de 500 euros
     * @param numeroCuenta número de cuenta (20 dígitos)
     * @param saldoInicial saldo inicial de la cuenta
     */
    public CuentaBancariaPreferente(String numeroCuenta, double saldoInicial) {
        super(numeroCuenta, saldoInicial);
        this.descubiertoMaximo = 500.0; // Descubierto por defecto
    }

    /**
     * Constructor que permite especificar el descubierto máximo
     * @param numeroCuenta número de cuenta (20 dígitos)
     * @param saldoInicial saldo inicial de la cuenta
     * @param descubiertoMaximo límite máximo de descubierto permitido
     * @throws IllegalArgumentException si el descubierto máximo es negativo
     */
    public CuentaBancariaPreferente(String numeroCuenta, double saldoInicial, double descubiertoMaximo) {
        super(numeroCuenta, saldoInicial);
        if (descubiertoMaximo < 0) {
            throw new IllegalArgumentException("El descubierto máximo no puede ser negativo");
        }
        this.descubiertoMaximo = descubiertoMaximo;
    }

    /**
     * Obtiene el descubierto máximo permitido
     * @return descubierto máximo
     */
    public double getDescubiertoMaximo() {
        return descubiertoMaximo;
    }

    /**
     * Establece el descubierto máximo permitido
     * @param descubiertoMaximo nuevo límite de descubierto
     * @throws IllegalArgumentException si el descubierto máximo es negativo
     */
    public void setDescubiertoMaximo(double descubiertoMaximo) {
        if (descubiertoMaximo < 0) {
            throw new IllegalArgumentException("El descubierto máximo no puede ser negativo");
        }
        this.descubiertoMaximo = descubiertoMaximo;
    }

    /**
     * Realiza un reintegro considerando el descubierto permitido
     * @param cantidad cantidad a retirar
     * @return true si el reintegro fue exitoso, false si excede el descubierto permitido
     */
    @Override
    public boolean reintegro(double cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad a retirar debe ser positiva");
        }
        
        // Verificar si el reintegro es posible con el descubierto
        double saldoAfterReintegro = saldo() - cantidad;
        if (saldoAfterReintegro >= -descubiertoMaximo) {
            // Ajustamos el saldo directamente, permitiendo saldo negativo hasta el límite
            modificarSaldo(-cantidad);
            return true;
        }
        return false;
    }

    /**
     * Calcula el descubierto disponible
     * @return cantidad disponible para descubierto
     */
    public double descubiertoDisponible() {
        double saldoActual = saldo();
        if (saldoActual >= 0) {
            return descubiertoMaximo;
        } else {
            return descubiertoMaximo + saldoActual; // saldoActual es negativo
        }
    }

    @Override
    public String toString() {
        String baseString = super.toString();
        // Insertar información de descubierto antes del paréntesis final
        int index = baseString.lastIndexOf(')');
        return baseString.substring(0, index) + 
               ", descubierto hasta " + String.format("%.0f", descubiertoMaximo) + " euros)";
    }
}