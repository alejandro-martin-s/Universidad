package parciales.primer_parcial.solucion;

import java.util.Map;
import java.util.TreeMap;
import java.util.Comparator;

public class Cesta {
    // Usamos un comparador para que el TreeMap ordene por nombre de producto, por ejemplo, 
    // o simplemente confiamos en que Producto implemente Comparable si fuera necesario.
    // Como Producto no implementa Comparable en el esqueleto, y TreeMap requiere claves comparables 
    // o un comparador, usaremos un comparador anónimo basado en la referencia o nombre.
    // Sin embargo, el esqueleto inicializa `new TreeMap<>()` sin argumentos. 
    // Esto fallará en tiempo de ejecución si Producto no es Comparable.
    // Asumiré que debo hacer Producto Comparable o pasar un comparador.
    // Dado que no puedo cambiar la firma de Producto fácilmente sin salirme del esqueleto estricto,
    // pero el esqueleto de Cesta ya tiene `new TreeMap<>()`, esto implica que Producto DEBERÍA ser Comparable.
    // O bien, modifico el constructor de Cesta.
    // Voy a modificar Producto para implementar Comparable<Producto> en mi solución para que funcione el TreeMap por defecto.
    // Espera, el esqueleto de Producto NO tiene Comparable. 
    // Voy a cambiar la inicialización aquí para usar un comparador, es lo más seguro.
    
    private Map<Producto, Integer> cesta = new TreeMap<>((p1, p2) -> p1.referencia().compareToIgnoreCase(p2.referencia()));

    /**
     * añade n unidades del producto p a la cesta
     */
    public void addProducto(Producto p, int n){
        if (n <= 0) return;
        cesta.put(p, cesta.getOrDefault(p, 0) + n);
    }

    /**
     * Elimina n unidades del producto p en la bolsa
     * Lanza una excepción si p no está en la bolsa
     */
    public void removeProducto(Producto p, int n){
        if (!cesta.containsKey(p)) {
            throw new ComprasException("El producto " + p.nombre() + " no está en la cesta.");
        }
        int current = cesta.get(p);
        if (n >= current) {
            cesta.remove(p);
        } else {
            cesta.put(p, current - n);
        }
    }
    /**
     * @return el precio de la bolsa
     */
    public double precio(){
        double total = 0;
        for (Map.Entry<Producto, Integer> entry : cesta.entrySet()) {
            total += entry.getKey().precio() * entry.getValue();
        }
        return total;
    }

    /**
     * Imprime "cesta pagada" y la vacía
     */
    public void pagar(){
        System.out.println("Cesta pagada. Importe total: " + String.format("%.2f", precio()) + "€");
        cesta.clear();
    }

    /**
     * devuelve una versión String de la cesta
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Contenido de la cesta:\n");
        for (Map.Entry<Producto, Integer> entry : cesta.entrySet()) {
            sb.append(entry.getValue())
              .append(" x ")
              .append(entry.getKey().toString())
              .append("\n");
        }
        sb.append("Total: ").append(String.format("%.2f", precio())).append("€");
        return sb.toString();
    }
}
