package clases.clase_2025_09_30;

public class Cliente implements Callback{
    private String nombre;
    public Cliente(String nombre){
        this.nombre = nombre;
    }
    @Override
    public void callback(int p) {
        System.out.println("callback llamado con "+p);
    }

    public void otroMetodo(int p){
        System.out.println("Este es el otro método de cliente "+p);
    }
}
