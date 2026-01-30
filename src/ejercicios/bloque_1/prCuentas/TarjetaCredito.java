package ejercicios.bloque_1.prCuentas;

import java.util.Arrays;
import java.util.Objects;
import java.util.Random;

/**
 * Clase que encapsula información de tarjetas de crédito asociadas a cuentas bancarias.
 * @author Primera Práctica
 * @version 1.0
 */
public class TarjetaCredito {
    private String numeroTarjeta;
    private String titular;
    private CuentaBancaria cuentaAsociada;
    private int[] codigoPIN;

    /**
     * Constructor de tarjeta de crédito
     * @param numeroTarjeta número de la tarjeta de crédito
     * @param titular nombre del titular de la tarjeta
     * @param cuenta cuenta bancaria asociada
     * @throws IllegalArgumentException si algún parámetro es null o vacío
     */
    public TarjetaCredito(String numeroTarjeta, String titular, CuentaBancaria cuenta) {
        if (numeroTarjeta == null || numeroTarjeta.trim().isEmpty()) {
            throw new IllegalArgumentException("El número de tarjeta no puede estar vacío");
        }
        if (titular == null || titular.trim().isEmpty()) {
            throw new IllegalArgumentException("El titular no puede estar vacío");
        }
        if (cuenta == null) {
            throw new IllegalArgumentException("La cuenta asociada no puede ser null");
        }

        this.numeroTarjeta = numeroTarjeta.trim();
        this.titular = titular.trim();
        this.cuentaAsociada = cuenta;
        this.codigoPIN = generarPINAleatorio();
    }

    /**
     * Genera un código PIN aleatorio de 4 dígitos
     * @return array con 4 dígitos aleatorios
     */
    private int[] generarPINAleatorio() {
        Random random = new Random();
        int[] pin = new int[4];
        for (int i = 0; i < 4; i++) {
            pin[i] = random.nextInt(10); // Dígitos del 0 al 9
        }
        return pin;
    }

    /**
     * Obtiene el número de tarjeta
     * @return número de tarjeta
     */
    public String getNumeroTarjeta() {
        return numeroTarjeta;
    }

    /**
     * Obtiene el titular de la tarjeta
     * @return nombre del titular
     */
    public String getTitular() {
        return titular;
    }

    /**
     * Obtiene una copia del código PIN
     * @return copia del array del código PIN
     */
    public int[] getCodigoPIN() {
        return Arrays.copyOf(codigoPIN, codigoPIN.length);
    }

    /**
     * Establece un nuevo código PIN
     * @param nuevoPIN array con 4 dígitos (0-9)
     * @throws IllegalArgumentException si el PIN no tiene 4 dígitos o contiene valores inválidos
     */
    public void setCodigoPIN(int[] nuevoPIN) {
        if (nuevoPIN == null || nuevoPIN.length != 4) {
            throw new IllegalArgumentException("El PIN debe tener exactamente 4 dígitos");
        }
        for (int digito : nuevoPIN) {
            if (digito < 0 || digito > 9) {
                throw new IllegalArgumentException("Todos los dígitos del PIN deben estar entre 0 y 9");
            }
        }
        this.codigoPIN = Arrays.copyOf(nuevoPIN, 4);
    }

    /**
     * Obtiene la cuenta bancaria asociada si el PIN es correcto
     * @param pin código PIN a verificar
     * @return cuenta bancaria si el PIN es correcto, null en caso contrario
     */
    public CuentaBancaria obtenerCuenta(int[] pin) {
        if (pin == null || pin.length != 4) {
            return null;
        }
        
        // Verificar que el PIN coincide usando Arrays.equals()
        if (Arrays.equals(pin, codigoPIN)) {
            return cuentaAsociada;
        }
        
        return null;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        TarjetaCredito that = (TarjetaCredito) obj;
        return Objects.equals(numeroTarjeta, that.numeroTarjeta);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numeroTarjeta);
    }

    @Override
    public String toString() {
        return "Tarjeta " + numeroTarjeta + " - Titular: " + titular + 
               " - Cuenta: " + cuentaAsociada.getNumeroCuenta();
    }
}