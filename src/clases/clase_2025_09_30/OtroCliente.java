package clases.clase_2025_09_30;

public class OtroCliente implements Callback {
    @Override
    public void callback(int p) {
        System.out.println("Esta es otra versión de Callback "+p);
    }
}
