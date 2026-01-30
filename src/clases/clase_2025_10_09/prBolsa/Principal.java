package clases.clase_2025_10_09.prBolsa;

public class Principal {
    static double precioBolsa(Bolsa<Producto> bolsa){
        double total = 0;
        for (Producto elem:bolsa){
            total += bolsa.numVeces(elem)*elem.getPrecio();
        }
        return total;
    }
    public static void main(String[] args) {
        Bolsa b = new Bolsa<Producto>();
        b.anyade(new Producto("Perfume",20),5);
        b.anyade(new Producto("Jersey", 40),7);
        System.out.println(b);
        System.out.println(precioBolsa(b));

    }
}
