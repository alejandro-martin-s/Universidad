package clases.clase_2025_10_14.EjemplosInterfacesFuncionales;
import clases.clase_2025_10_14.Datos.*;

import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;


public class Principal {
    static void imprimeNombres(List<Estudiante> estudiantes){
        System.out.println("Nombres de los estudiantes");
        estudiantes.forEach(estudiante -> System.out.println(estudiante.nombre()));
    }
    static void imprimeNombres2Curso(List<Estudiante> estudiantes){
        System.out.println("Estudiantes de 2o curso");
        estudiantes.forEach(estudiante -> {
            if (estudiante.curso()==2)
                System.out.println(estudiante.nombre());});
    }
    static Predicate<Estudiante> p1 = estudiante -> estudiante.curso()>=3;
    static Predicate<Estudiante> p2 = estudiante -> estudiante.nota()>7;

    static Predicate<Estudiante> p3 = estudiante -> estudiante.actividades().contains("fútbol");
    static void filtra(List<Estudiante> estudiantes,Predicate<Estudiante> p){
        estudiantes.forEach(
                estudiante ->
                {if (p.test(estudiante))
                    System.out.println(estudiante);
                }
                );
    }
    static Function<Estudiante,List<String>> estActividades =
            Estudiante::actividades;

    static Function<List<Estudiante>, Map<String,List<String>>> mapaActividades =
            estudiantes-> {
                Map<String,List<String>> mapa = new HashMap<>();
                estudiantes.forEach(estudiante ->mapa.put(estudiante.nombre(),estudiante.actividades()));
                return mapa;
            };

    static Function<List<Estudiante>,List<String>> listaActividades =
            estudiantes -> {
                List<String> l = new ArrayList<>();
                estudiantes.forEach(estudiante -> l.addAll(estudiante.actividades()));
                return l;
            };

    static Function<List<Estudiante>,Set<String>> listaActividadesDistintas =
            estudiantes -> {
                Set<String> set = new HashSet<>();
                estudiantes.forEach(estudiante -> set.addAll(estudiante.actividades()));
                return set;
            };

    public static void main(String[] args) {
        List<Estudiante> estudiantes = BaseDatosEstudiantes.grupoDeEstudiantes();
        estudiantes.forEach(System.out::println);
        imprimeNombres(estudiantes);
        imprimeNombres2Curso(estudiantes);
        System.out.println("Estudiantes de 3 y 4 curso");
        filtra(estudiantes,p1);
        System.out.println("Estudiantes con nota superior a 7");
        filtra(estudiantes,p2);
        System.out.println("Estudiantes que juegan al fútbol");
        filtra(estudiantes,p3);
        System.out.println("Lista de actividades");
        estudiantes.forEach(estudiante ->
            System.out.println(estudiante.nombre() + ": " +estActividades.apply(estudiante))
        );
        System.out.println("Mapa de actividades");
        System.out.println(mapaActividades.apply(estudiantes));
        System.out.println("Lista de las actividades de todos los estudiantes");
        System.out.println(listaActividades.apply(estudiantes));
        System.out.println("Lista de las actividades de todos los estudiantes distintas");
        System.out.println(listaActividadesDistintas.apply(estudiantes));
        //Ejercicios con streams
        List<Estudiante> lista = BaseDatosEstudiantes.grupoDeEstudiantes();
        System.out.println("Nota de los estudiantes");
        lista.stream().map(Estudiante::nota).forEach(System.out::println);
        System.out.println("Notas de los estudiantes mayores que 7");
        lista.stream().map(Estudiante::nota).filter(n->n>7).forEach(System.out::println);
        System.out.println("Número de estudiantes de 3 y 4");
        System.out.println(lista.stream().filter(estudiante -> estudiante.curso()>=3).count());
        System.out.println("Estudiantes que juegan al fútbol");
        lista.stream().filter(estudiante -> estudiante.actividades().contains("fútbol")).map(Estudiante::nombre).forEach(System.out::println);
        System.out.println("Nota Media de los estudiantes");
        System.out.println(lista.stream().map(Estudiante::nota).reduce(0, Integer::sum)/lista.stream().count());

        System.out.println("Lista de las actividades de todos los estudiantes");
        lista.stream().map(Estudiante::actividades).flatMap(Collection::stream).distinct().
                forEach(System.out::println);

    }
}
