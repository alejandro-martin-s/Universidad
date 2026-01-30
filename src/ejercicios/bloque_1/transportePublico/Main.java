package ejercicios.bloque_1.transportePublico;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        // Crear la red de transporte (no dirigida)
        RedTransporte red = new RedTransporte();

        // Crear algunas estaciones
        Estacion sol = new Estacion("M-01", "Sol", 1);
        Estacion granVia = new Estacion("M-02", "Gran Vía", 1);
        Estacion callao = new Estacion("M-03", "Callao", 1);
        Estacion tribunal = new Estacion("M-04", "Tribunal", 1);
        Estacion chueca = new Estacion("M-05", "Chueca", 1);
        Estacion goya = new Estacion("M-06", "Goya", 2);
        Estacion retiro = new Estacion("M-07", "Retiro", 2);
        Estacion atocha = new Estacion("M-08", "Atocha", 2);

        // Añadir las estaciones a la red
        Arrays.asList(sol, granVia, callao, tribunal, chueca, goya, retiro, atocha)
              .forEach(red::nuevaEstacion);

        // Crear conexiones bidireccionales (tiempo en minutos)
        red.nuevaConexion(sol, granVia, 2);
        red.nuevaConexion(sol, callao, 3);
        red.nuevaConexion(granVia, tribunal, 2);
        red.nuevaConexion(callao, tribunal, 1);
        red.nuevaConexion(chueca, tribunal, 3);
        red.nuevaConexion(granVia, chueca, 2);
        red.nuevaConexion(chueca, goya, 4);
        red.nuevaConexion(goya, retiro, 3);
        red.nuevaConexion(retiro, atocha, 5);

        // Mostrar toda la red
        System.out.println("=== RED COMPLETA ===");
        red.imprimeRed();

        // Mostrar conexiones directas de una estación
        System.out.println("\nConexiones directas desde Tribunal:");
        red.conexionesDirectas(tribunal).forEach(System.out::println);

        // Comprobar si hay ruta entre estaciones (BFS)
        System.out.println("\n¿Hay ruta entre Sol y Atocha?");
        System.out.println(red.hayRuta(sol, atocha) ? "Sí, hay ruta" : "No hay ruta");

        System.out.println("\n¿Hay ruta entre Sol y una estación inexistente?");
        try {
            Estacion fake = new Estacion("M-99", "Ficticia", 9);
            System.out.println(red.hayRuta(sol, fake));
        } catch (GrafoException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Mostrar estaciones por zona
        System.out.println("\nEstaciones en zona 1:");
        red.estacionesPorZona(1).forEach(System.out::println);

        // Mostrar nombres ordenados alfabéticamente
        System.out.println("\nNombres de estaciones ordenados:");
        red.nombresOrdenados().forEach(System.out::println);


        // Mostrar conteo por zona (si tienes método con Streams)
        System.out.println("\nNúmero de estaciones por zona:");
        red.contarPorZona().forEach((zona, total) ->
                System.out.println("Zona " + zona + ": " + total + " estaciones"));
    }
}
