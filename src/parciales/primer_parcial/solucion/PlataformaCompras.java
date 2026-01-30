package parciales.primer_parcial.solucion;

import java.util.*;
import java.util.stream.Collectors;

public class PlataformaCompras {
    private Map<Cliente, Cesta> comprasActivas = new HashMap<>();
    private Set<Cliente> clientes = new HashSet<>();

    /**
     * crea una nueva compra activa en la plataforma.
     * Lanza una excepción si c ya tiene una compra activa
     */
    public void crearNuevaCompra(Cliente c){
        if (comprasActivas.containsKey(c)) {
            throw new ComprasException("El cliente " + c.nombre() + " ya tiene una compra activa.");
        }
        clientes.add(c); // Aseguramos que el cliente esté registrado
        comprasActivas.put(c, new Cesta());
    }

    public void nuevaCompra(Cliente c, Producto p, int n){
        if (!comprasActivas.containsKey(c)) {
            throw new ComprasException("El cliente " + c.nombre() + " no tiene una compra activa iniciada.");
        }
        comprasActivas.get(c).addProducto(p, n);
    }

    public void eliminaProducto(Cliente c, Producto p, int n){
        if (!comprasActivas.containsKey(c)) {
            throw new ComprasException("El cliente " + c.nombre() + " no tiene una compra activa.");
        }
        comprasActivas.get(c).removeProducto(p, n);
    }

    public double precioCesta(Cliente c){
        if (!comprasActivas.containsKey(c)) {
            throw new ComprasException("El cliente " + c.nombre() + " no tiene una compra activa.");
        }
        return comprasActivas.get(c).precio();
    }

    public void imprimirNombreClientesActivos(){
        System.out.println("Clientes con compras activas:");
        for (Cliente c : comprasActivas.keySet()) {
            System.out.println("- " + c.nombre());
        }
    }

    public void imprimirCesta(Cliente c){
        if (!comprasActivas.containsKey(c)) {
            System.out.println("El cliente " + c.nombre() + " no tiene cesta activa.");
            return;
        }
        System.out.println("Cesta de " + c.nombre() + ":");
        System.out.println(comprasActivas.get(c));
    }

    public void pagar(Cliente c){
        if (!comprasActivas.containsKey(c)) {
            throw new ComprasException("El cliente " + c.nombre() + " no tiene nada que pagar.");
        }
        Cesta cesta = comprasActivas.get(c);
        cesta.pagar();
        comprasActivas.remove(c);
    }

    public List<String> dniClientes(){
        return clientes.stream()
                .map(Cliente::dni)
                .collect(Collectors.toList());
    }

    public List<Cliente> listaClientesVip(){
        return clientes.stream()
                .filter(Cliente::esVip)
                .collect(Collectors.toList());
    }

    public List<Cliente> clientesActivos(){
        return new ArrayList<>(comprasActivas.keySet());
    }
}
