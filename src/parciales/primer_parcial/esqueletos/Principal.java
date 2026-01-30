package parciales.primer_parcial.esqueletos;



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
      //  Producto p2 = new ProductoRebajado("Ratón inalámbrico", "P002", 25, 0.2); //DESCOMENTAR TRAS IMPLEMENTAR ProductoRebajado
        Producto p3 = new Producto("Monitor 27\"", "P003", 150);
      //  Producto p4 = new ProductoRebajado("Auriculares Bluetooth", "P004", 80, 0.1); //DESCOMENTAR TRAS IMPLEMENTAR ProductoRebajado
        Producto p5 = new Producto("Teclado mecánico", "P005", 90);
       // Producto p6 = new ProductoRebajado("Altavoz portátil", "P006", 60, 0.25); //DESCOMENTAR TRAS IMPLEMENTAR ProductoRebajado

        // --- Registro de compras ---
        plataforma.crearNuevaCompra(ana);
        plataforma.crearNuevaCompra(bob);
        plataforma.crearNuevaCompra(carla);
        plataforma.crearNuevaCompra(david);
        plataforma.crearNuevaCompra(elena);
        plataforma.crearNuevaCompra(fran);
        //Descomentar para probar la excepción
        /*
        try {
            // error provocado: cliente sin compra activa
            plataforma.nuevaCompra(new Cliente("Luis", "111376644L"), p1, 1);
        } catch (ComprasException e) {
            System.out.println("⚠️ Error controlado: " + e.getMessage());;
        }
         */
        // --- Compras ---
        plataforma.nuevaCompra(ana, p1, 1);
      //  plataforma.nuevaCompra(ana, p2, 2); //DESCOMENTAR TRAS IMPLEMENTAR ProductoRebajado
      //  plataforma.nuevaCompra(ana, p6, 1);

        plataforma.nuevaCompra(bob, p3, 1);
      //  plataforma.nuevaCompra(bob, p4, 1); //DESCOMENTAR TRAS IMPLEMENTAR ProductoRebajado
      //  plataforma.nuevaCompra(bob, p6, 2);

     //   plataforma.nuevaCompra(carla, p2, 1);
        plataforma.nuevaCompra(carla, p5, 1);

        plataforma.nuevaCompra(david, p1, 2);
        plataforma.nuevaCompra(david, p3, 1);
      //  plataforma.nuevaCompra(david, p4, 2);//DESCOMENTAR TRAS IMPLEMENTAR ProductoRebajado

      //  plataforma.nuevaCompra(elena, p2, 3);
        plataforma.nuevaCompra(elena, p5, 1);

        plataforma.nuevaCompra(fran, p1, 1);
       // plataforma.nuevaCompra(fran, p6, 2); //DESCOMENTAR TRAS IMPLEMENTAR ProductoRebajado

        //Descomentar para probar la excepción
        /*
        try {
            // error provocado: eliminar producto inexistente
            plataforma.eliminaProducto(ana, p5, 1);
        } catch (ComprasException e) {
            System.out.println("⚠️ Error controlado: " + e.getMessage());
        }
         */
        // --- Mostrar información ---
        System.out.println("=== CLIENTES CON COMPRAS ACTIVAS ===");
        plataforma.imprimirNombreClientesActivos();

        System.out.println("\n=== DETALLE DE CESTAS ===");

        for (Cliente c : plataforma.clientesActivos()) {
            System.out.println("\nCesta de " + c.nombre() + (c.esVip() ? " (VIP)" : "") + ":");
            plataforma.imprimirCesta(c);
            System.out.println("Precio total: " + plataforma.precioCesta(c) + "€");
        }

        System.out.println("\n=== DNIs DE TODOS LOS CLIENTES ===");
        plataforma.dniClientes().forEach(System.out::println);

        System.out.println("\n=== CLIENTES VIP ===");
        plataforma.listaClientesVip().forEach(System.out::println);

        System.out.println("\n=== PAGO DE TODAS LAS CESTAS ===");
        for (Cliente c : plataforma.clientesActivos()) {
            plataforma.pagar(c);
        }

        System.out.println("\n=== CLIENTES ACTIVOS TRAS PAGAR ===");
        plataforma.imprimirNombreClientesActivos();
    }
}
