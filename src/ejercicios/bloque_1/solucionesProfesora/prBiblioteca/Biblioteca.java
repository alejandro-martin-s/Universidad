package ejercicios.bloque_1.solucionesProfesora.prBiblioteca;
import java.util.*;
import java.util.function.*;
public class Biblioteca<T extends Publicacion> {

    private Map<T,Integer> ejemplares = new HashMap<>();

    public void addEjemplar(T t){
        if (ejemplares.containsKey(t)){
            ejemplares.put(t,ejemplares.get(t)+1);
        } else {
            ejemplares.put(t,1);
        }
    }

    public void addEjemplares(T t,int n){
        for (int i=0; i<n; i++)
            addEjemplar(t);
    }

    public void eliminaEjemplar(T t){
        if (ejemplares.containsKey(t)){
            if (ejemplares.get(t)==1) ejemplares.remove(0);
            else ejemplares.put(t,ejemplares.get(t)-1);
        }
    }

    public void eliminaEjemplares(T t,int n){
        for (int i=0; i<n; i++)
            eliminaEjemplar(t);
    }

    public void mostrarBiblioteca(){
        for (T t:ejemplares.keySet()){
            System.out.println(t +": "+ejemplares.get(t)+" ejemplares");
        }
    }
    public List<String> listaTitulos(){
        return ejemplares.keySet().stream().map(Publicacion::titulo).toList();
    }

    public int numEjemplares(String titulo){
        List<T> lista = ejemplares.keySet().stream().filter(p->p.titulo().equals(titulo)).toList();
        int n=0;
        for (T p:lista)
            n += ejemplares.get(p);
        return n;
    }
    public int numEjemplares(){
        return ejemplares.values().stream().reduce(0,Integer::sum);
    }

    public Set<String> autores(){
        return new HashSet<String>(ejemplares.keySet().stream().map(Publicacion::autores).flatMap(Collection::stream).toList());
    }

    public List<String> filtra(Predicate<T> predicate){
        return ejemplares.keySet().stream().filter(predicate).map(Publicacion::titulo).toList();
    }
    public List<T> ordena(){
        return ejemplares.keySet().stream().sorted().toList();
    }
}
