package ejercicios.bloque_1.solucionesProfesora.prAsignaturas;

public class Principal {

    public static void main(String[] args) {

        Asignatura prog1 = new Asignatura("PRG-101", "Programación I", 1);
        Asignatura prog2 = new Asignatura("PRG-201", "Programación II", 2);
        Asignatura poo   = new Asignatura("POO-202", "Programación Orientada a Objetos", 2);
        Asignatura so    = new Asignatura("SO-301", "Sistemas Operativos", 3);
        Asignatura sdist = new Asignatura("SD-401", "Sistemas Distribuidos", 4);

        GrafoUniversidad grafo = new GrafoUniversidad();
        grafo.nuevaAsig(prog1);
        grafo.nuevaAsig(prog2);
        grafo.nuevaAsig(poo);
        grafo.nuevaAsig(so);
        grafo.nuevaAsig(sdist);

        grafo.nuevoPre(prog1,prog2);
        grafo.nuevoPre(prog2,poo);
        grafo.nuevoPre(poo,so);
        grafo.nuevoPre(so,sdist);

        System.out.println("\n\nAsignaturas del plan de estudios y sus dependencias");
        grafo.imprimeDependencias();

        System.out.println("\n\nAsignaturas que dependen de POO:");
        grafo.dependencias(poo).forEach(System.out::println);

        System.out.println("\n\nTodos los prerrequisitos de 'Sistemas Distribuidos':");
        grafo.prerrequisitos(sdist).forEach(System.out::println);


    }


}
