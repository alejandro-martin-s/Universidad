package clases.clase_2025_09_30;

public class Principal {
    public static void main(String[] args) {
        Callback cliente = new Cliente("pepe");
        Callback otro = new OtroCliente();
        cliente.callback(42);
        otro.callback(87);
        cliente = otro;
        ((Cliente) cliente).otroMetodo(42);
    }
}
