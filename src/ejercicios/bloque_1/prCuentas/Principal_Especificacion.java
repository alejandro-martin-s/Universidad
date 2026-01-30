package ejercicios.bloque_1.prCuentas;

import java.util.Arrays;

public class Principal_Especificacion {
	public static void main(String[] args) {
		System.out.println("=== Demo prCuentas ===\n");

		// 1) CuentaBancaria estándar
		CuentaBancaria cb = new CuentaBancaria("00087839550123456789", 3000);
		cb.añadirTitular("Ana Pérez");
		cb.añadirTitular("Luis Gómez");
		cb.ingreso(500);
		boolean ok = cb.reintegro(1000);
		System.out.println("Cuenta estándar: " + cb + " | reintegro 1000=" + ok);
		System.out.println("¿Es titular Luis? " + cb.esTitular("Luis Gómez"));

		// 2) CuentaBancariaPreferente con descubierto
		CuentaBancariaPreferente cbp = new CuentaBancariaPreferente("00000000000000000001", 100, 500);
		System.out.println("Pref antes: " + cbp);
		boolean ok1 = cbp.reintegro(550); // saldo -> -450 (dentro del descubierto)
		boolean ok2 = cbp.reintegro(100); // intentaría -550 (excede descubierto), debería ser false
		System.out.println("Pref después: " + cbp + " | reintegro550=" + ok1 + ", reintegro100=" + ok2);

		// 3) Tarjeta de crédito
		TarjetaCredito tc = new TarjetaCredito("4111111111111111", "Ana Pérez", cbp);
		int[] pinReal = tc.getCodigoPIN();
		System.out.println("PIN generado: " + Arrays.toString(pinReal));
		int[] pinMalo = new int[]{9,9,9,9};
		System.out.println("Cuenta con PIN malo: " + tc.obtenerCuenta(pinMalo));
		System.out.println("Cuenta con PIN real: " + (tc.obtenerCuenta(pinReal) != null ? tc.obtenerCuenta(pinReal).getNumeroCuenta() : null));
	}
}
