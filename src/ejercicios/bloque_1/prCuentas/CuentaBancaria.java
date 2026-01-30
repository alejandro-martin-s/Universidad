package ejercicios.bloque_1.prCuentas;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Clase que representa una cuenta bancaria básica con número de cuenta de 20 dígitos,
 * saldo y gestión de titulares.
 * @author Primera Práctica
 * @version 1.0
 */
public class CuentaBancaria {
    private String numeroCuenta;
    private double saldo;
    private List<String> titulares;

    /**
     * Constructor de cuenta bancaria
     * @param numeroCuenta número de cuenta (debe tener exactamente 20 dígitos)
     * @param saldoInicial saldo inicial de la cuenta
     * @throws IllegalArgumentException si el número de cuenta no tiene 20 dígitos o el saldo es negativo
     */
    public CuentaBancaria(String numeroCuenta, double saldoInicial) {
        if (numeroCuenta == null || numeroCuenta.length() != 20 || !numeroCuenta.matches("\\d{20}")) {
            throw new IllegalArgumentException("El número de cuenta debe tener exactamente 20 dígitos");
        }
        if (saldoInicial < 0) {
            throw new IllegalArgumentException("El saldo inicial no puede ser negativo");
        }
        
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial;
        this.titulares = new ArrayList<>();
    }

    /**
     * Consulta el saldo actual de la cuenta
     * @return saldo actual
     */
    public double saldo() {
        return saldo;
    }

    /**
     * Realiza un ingreso en la cuenta
     * @param cantidad cantidad a ingresar (debe ser positiva)
     * @throws IllegalArgumentException si la cantidad no es positiva
     */
    public void ingreso(double cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad a ingresar debe ser positiva");
        }
        saldo += cantidad;
    }

    /**
     * Realiza un reintegro de la cuenta
     * @param cantidad cantidad a retirar
     * @return true si el reintegro fue exitoso, false si no hay saldo suficiente
     */
    public boolean reintegro(double cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad a retirar debe ser positiva");
        }
        if (saldo >= cantidad) {
            saldo -= cantidad;
            return true;
        }
        return false;
    }

    /**
     * Método protegido para que las subclases puedan ajustar el saldo directamente.
     * No realiza validaciones; usar con responsabilidad desde subclases.
     */
    protected void modificarSaldo(double delta) {
        this.saldo += delta;
    }

    /**
     * Añade un titular a la cuenta
     * @param nombre nombre del titular a añadir
     * @throws IllegalArgumentException si el nombre es null o vacío
     */
    public void añadirTitular(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del titular no puede estar vacío");
        }
        String nombreLimpio = nombre.trim();
        if (!titulares.contains(nombreLimpio)) {
            titulares.add(nombreLimpio);
        }
    }

    /**
     * Verifica si una persona es titular de la cuenta
     * @param nombre nombre a verificar
     * @return true si es titular, false en caso contrario
     */
    public boolean esTitular(String nombre) {
        if (nombre == null) {
            return false;
        }
        return titulares.contains(nombre.trim());
    }

    /**
     * Obtiene el número de cuenta
     * @return número de cuenta
     */
    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    /**
     * Obtiene una copia de la lista de titulares
     * @return lista de titulares
     */
    public List<String> getTitulares() {
        return new ArrayList<>(titulares);
    }

    @Override
    public String toString() {
        return numeroCuenta + "(" + String.format("%.0f", saldo) + " euros)";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        CuentaBancaria that = (CuentaBancaria) obj;
        return Objects.equals(numeroCuenta, that.numeroCuenta);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numeroCuenta);
    }
}