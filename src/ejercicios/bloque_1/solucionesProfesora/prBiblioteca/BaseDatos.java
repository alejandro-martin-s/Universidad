package ejercicios.bloque_1.solucionesProfesora.prBiblioteca;
import java.util.*;
public class BaseDatos {

    static List<Publicacion> libros = List.of(
            new Libro("Clean Code", 2008,"Robert C. Martin"),
            new Libro("Clean Architecture",2017, "Robert C. Martin"),
            new Libro("The Pragmatic Programmer", 2019,"Andrew Hunt","David Thomas"),
            new Libro("Effective Java",2018, "Joshua Bloch"),
            new Libro("Design Patterns: Elements of Reusable Object-Oriented Software",1994,
                    "Erich Gamma","Richard Helm","Ralph Johnson","John Vlissides"),
            new Libro("Refactoring: Improving the Design of Existing Code", 2018,"Martin Fowler"),
            new Libro("Head First Design Patterns", 2020,"Eric Freeman", "Elisabeth Robson"),
            new Libro("Introduction to Algorithms", 2022,"Thomas H. Cormen","Charles E. Leiserson", "Ronald L. Rivest", "Clifford Stein"),
            new Libro("Artificial Intelligence: A Modern Approach", 2020,"Stuart Russell", "Peter Norvig"),
            new Libro("Java Concurrency in Practice", 2006,"Brian Goetz"),
            new Libro("Patterns of Enterprise Application Architecture", 2002,"Martin Fowler"),
            new Libro("Domain-Driven Design", 2003,"Eric Evans"),
            new Libro("Structure and Interpretation of Computer Programs",1996, "Harold Abelson","Gerald Jay Sussman"),
            new Libro("Operating System Concepts", 2018,"Abraham Silberschatz", "Peter Baer Galvin", "Greg Gagne"),
            new Libro("Computer Networks", 2020,"Andrew S. Tanenbaum", "David J. Wetherall"),
            new Libro("Database System Concepts", 2020, "Abraham Silberschatz", "Henry F. Korth", "S. Sudarshan"),
            new Libro("Modern Operating Systems", 2022,"Andrew S. Tanenbaum", "Herbert Bos"),
            new Libro("Compilers: Principles, Techniques, and Tools",2006,
                    "Alfred V. Aho", "Monica S. Lam", "Ravi Sethi", "Jeffrey D. Ullman"),
            new Libro("Distributed Systems: Principles and Paradigms", 2007,"Andrew S. Tanenbaum", "Maarten Van Steen"),
            new Libro("The Mythical Man-Month", 1995,"Frederick P. Brooks Jr.")
    );

    public static List<Publicacion> libros() {
        return libros;
    }

}
