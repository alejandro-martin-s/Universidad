package parciales.primer_parcial.esqueletos;

import java.util.*;


public class PlataformaCompras {
    private Map<Cliente, Cesta> comprasActivas = new HashMap<>();
    private Set<Cliente> clientes = new HashSet<>();

    /**
     * crea una nueva compra activa en la plataforma.
     * Lanza una excepción si c ya tiene una compra activa
     */
    public void crearNuevaCompra(Cliente c){

    }
    public void nuevaCompra(Cliente c, Producto p, int n){

    }
    public void eliminaProducto(Cliente c, Producto p, int n){

    }
    public double precioCesta(Cliente c){
        return 0; //modificar
    }
    public void imprimirNombreClientesActivos(){

    }
    public void imprimirCesta(Cliente c){

    }
    public void pagar(Cliente c){

    }

    public List<String> dniClientes(){
        return null; //modificar
    }

    public List<Cliente> listaClientesVip(){
        return null;//modificar
    }
    public List<Cliente> clientesActivos(){
        return null;//modificar
    }
}
