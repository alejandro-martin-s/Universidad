package ejercicios.bloque_1.prArboles;

import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class Principal {

    public static void main(String[] args) {
        Empleado ceo = new Empleado("Laura Gómez", "Directora General", 90000);
        JerarquiaEmpleados empresa = new JerarquiaEmpleados(ceo);

        NodoArbol<Empleado> director = empresa.director();

        // Añadir mandos intermedios
        Empleado jefeIT = new Empleado("Carlos Ruiz", "Jefe de IT", 60000);
        Empleado jefeVentas = new Empleado("Ana Pérez", "Jefa de Ventas", 58000);

        NodoArbol<Empleado> nodoIT = new NodoArbol<>(jefeIT);
        NodoArbol<Empleado> nodoVentas = new NodoArbol<>(jefeVentas);
        director.nuevoHijo(nodoIT);
        director.nuevoHijo(nodoVentas);

        // Añadir subordinados
        empresa.nuevoEmpleado(nodoIT, new Empleado("Marta López", "Desarrolladora", 42000));
        empresa.nuevoEmpleado(nodoIT, new Empleado("Sergio Díaz", "Administrador de Sistemas", 40000));
        empresa.nuevoEmpleado(nodoVentas, new Empleado("Lucía Torres", "Ejecutiva de cuentas", 39000));

        // Mostrar organigrama
        System.out.println("Estructura de la empresa:");
        empresa.imprimeJerarquia();

        // Contar empleados
        System.out.println("\nNúmero total de empleados: " + empresa.numEmpleados());

        // Buscar empleados con salario > 50k
        System.out.println("\nEmpleados con salario > 50.000 €:");
        Predicate<Empleado> salarioAlto = emp -> emp.sueldo() > 50000;
        empresa.empleados().stream()
                .filter(salarioAlto)
                .forEach(System.out::println);

        System.out.println("\nNombres de los empleados:");
        Function<Empleado, String> obtenerNombre = Empleado::nombre;
        empresa.empleados().stream()
                .map(obtenerNombre)
                .forEach(System.out::println);

        System.out.println("\nNombres de los empleados con salario >50.000 €:");
        empresa.empleados().stream()
                .filter(salarioAlto)
                .map(obtenerNombre)
                .forEach(System.out::println);




    }

}


