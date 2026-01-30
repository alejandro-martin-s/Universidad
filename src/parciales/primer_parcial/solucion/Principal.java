package parciales.primer_parcial.solucion;

public class Principal {
    public static void main(String[] args) {
        PlataformaCompras plataforma = new PlataformaCompras();

        // --- Clientes ---
        Cliente ana = new Cliente("Ana", "12312312A");
        Cliente bob = new Cliente("Bob", "45623669B", true);
        Cliente carla = new Cliente("Carla", "89654789C");
        Cliente david = new Cliente("David", "33778321D", true);
        Cliente elena = new Cliente("Elena", "14186654E");
        Cliente fran = new Cliente("Fran", "44567987F", true);

        // --- Productos ---
        Producto p1 = new Producto("Portátil", "P001", 1000);
        Producto p2 = new ProductoRebajado("Ratón inalámbrico", "P002", 25, 0.2); 
        Producto p3 = new Producto("Monitor 27\"", "P003", 150);
        Producto p4 = new ProductoRebajado("Auriculares Bluetooth", "P004", 80, 0.1); 
        Producto p5 = new Producto("Teclado mecánico", "P005", 90);
        Producto p6 = new ProductoRebajado("Altavoz portátil", "P006", 60, 0.25); 

        // --- Registro de compras ---
        System.out.println("--- Creando compras ---");
        plataforma.crearNuevaCompra(ana);
        plataforma.crearNuevaCompra(bob);
        plataforma.crearNuevaCompra(carla);
        plataforma.crearNuevaCompra(david);
        plataforma.crearNuevaCompra(elena);
        plataforma.crearNuevaCompra(fran);

        //Descomentar para probar la excepción
        
        try {
            System.out.println("\n--- Probando excepción de compra duplicada ---");
            // error provocado: cliente ya tiene compra activa (si intentamos crearla de nuevo)
            // O error provocado: cliente sin compra activa (si intentamos añadir producto a alguien que no está)
            // El ejemplo original decía: plataforma.nuevaCompra(new Cliente("Luis", "111376644L"), p1, 1);
            plataforma.nuevaCompra(new Cliente("Luis", "111376644L"), p1, 1);
        } catch (ComprasException e) {
            System.out.println("⚠️ Error controlado: " + e.getMessage());;
        }
         
        // --- Compras ---
        System.out.println("\n--- Añadiendo productos ---");
        plataforma.nuevaCompra(ana, p1, 1);
        plataforma.nuevaCompra(ana, p2, 2); 
        plataforma.nuevaCompra(ana, p6, 1);

        plataforma.nuevaCompra(bob, p3, 1);
        plataforma.nuevaCompra(bob, p4, 1); 
        plataforma.nuevaCompra(bob, p6, 2);

        plataforma.nuevaCompra(carla, p2, 1);
        
        // --- Pruebas de salida ---
        System.out.println("\n--- Imprimiendo cestas ---");
        plataforma.imprimirCesta(ana);
        plataforma.imprimirCesta(bob);

        System.out.println("\n--- Clientes VIP ---");
        System.out.println(plataforma.listaClientesVip());

        System.out.println("\n--- Pagando ---");
        plataforma.pagar(ana);
        
        System.out.println("\n--- Clientes activos tras pago de Ana ---");
        plataforma.imprimirNombreClientesActivos();
    }
}
