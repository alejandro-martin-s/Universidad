package ejercicios.bloque_1.solucionesProfesora.prBiblioteca;
import java.util.*;
public class Principal {
    public static void main(String[] args) {
        Random r = new Random();
        Biblioteca<Publicacion> biblioteca = new Biblioteca<>();
        for (Publicacion p:BaseDatos.libros){
            biblioteca.addEjemplares(p,r.nextInt(10+1));
        }
        System.out.println("INVENTARIO DE LA BIBLIOTECA");
        biblioteca.mostrarBiblioteca();
        System.out.println();
        System.out.println();
        System.out.println("TÍTULOS DE LA BIBLIOTECA");
        biblioteca.listaTitulos().forEach(System.out::println);
        System.out.println();
        System.out.println();
        System.out.println("NÚMERO DE EJEMPLARES QUE HAY EN LA BIBLIOTECA");
        System.out.println(biblioteca.numEjemplares());
        System.out.println();
        System.out.println();
        System.out.println("LISTA DE AUTORES");

        biblioteca.autores().forEach(System.out::println);
        System.out.println();
        System.out.println();
        System.out.println("PUBLICACIONES CON UN SOLO AUTOR");
        biblioteca.filtra(publicacion -> publicacion.autores().size()==1).forEach(System.out::println);
        System.out.println();
        System.out.println();
        System.out.println("PUBLICACIONES POSTERIORES A 2019");
        biblioteca.filtra(publicacion -> publicacion.año()>=2000).forEach(System.out::println);
        System.out.println();
        System.out.println();
        System.out.println("LIBROS DEL PUBLICADOS POR Andrew S. Tanenbaum");
        biblioteca.filtra(publicacion ->publicacion.autores().contains("Andrew S. Tanenbaum")).forEach(System.out::println);
        System.out.println();
        System.out.println();
        System.out.println("NÚMERO DE EJEMPLARES DEL LIBRO CON TÍTULO Domain-Driven Design");
        System.out.println(biblioteca.numEjemplares("Domain-Driven Design"));
        System.out.println("LIBROS ORDENADOS");
        biblioteca.ordena().forEach(System.out::println);
    }
}
