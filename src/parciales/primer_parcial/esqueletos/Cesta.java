package parciales.primer_parcial.esqueletos;

import java.util.Map;
import java.util.TreeMap;

public class Cesta {
    private Map<Producto,Integer> cesta = new TreeMap<>();

    /**
     * añade n unidades del producto p a la cesta
     */
    public void addProducto(Producto p, int n){

    }

    /**
     * Elimina n unidades del producto p en la bolsa
     * Lanza una excepción si p no está en la bolsa
     */
    public void removeProducto(Producto p, int n){

    }
    /**
     * @return el precio de la bolsa
     */
    public double precio(){
        return 0; //modificar
    }

    /**
     * Imprime "cesta pagada" y la vacía
     */
    public void pagar(){
    }

    /**
     * devuelve una versión String de la cesta
     */
    @Override
    public String toString() {
        return  ""; //modificar
    }
}
