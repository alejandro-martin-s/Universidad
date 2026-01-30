package ejercicios.bloque_1.prBiblioteca;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Biblioteca<T extends Publicacion> {

    private Map<T,Integer> ejemplares = new HashMap<>();

    public void addEjemplar(T t){
        ejemplares.put(t, ejemplares.getOrDefault(t, 0) + 1);
    }

    public void addEjemplares(T t,int n){
        ejemplares.put(t, ejemplares.getOrDefault(t, 0) + n);
    }

    public void removeEjemplar(T t){
        if (ejemplares.containsKey(t)) {
            int cantidad = ejemplares.get(t);
            if (cantidad <= 1) {
                ejemplares.remove(t);
            } else {
                ejemplares.put(t, cantidad - 1);
            }
        }
    }

    public void removeEjemplares(T t,int n){
        if (ejemplares.containsKey(t)) {
            int cantidad = ejemplares.get(t);
            if (cantidad <= n) {
                ejemplares.remove(t);
            } else {
                ejemplares.put(t, cantidad - n);
            }
        }
    }

    public void mostrarBiblioteca(){
        for (Map.Entry<T, Integer> entry : ejemplares.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " ejemplares");
        }
    }
    
    public List<String> listaTitulos(){
        return ejemplares.keySet().stream()
                .map(Publicacion::titulo)
                .collect(Collectors.toList());
    }

    public int numEjemplares(String titulo){
        return ejemplares.entrySet().stream()
                .filter(entry -> entry.getKey().titulo().equals(titulo))
                .mapToInt(Map.Entry::getValue)
                .sum();
    }
    
    public int numEjemplares(){
        return ejemplares.values().stream()
                .mapToInt(Integer::intValue)
                .sum();
    }

    public Set<String> autores(){
        Set<String> todosAutores = new TreeSet<>();
        for (T publicacion : ejemplares.keySet()) {
            todosAutores.addAll(publicacion.autores());
        }
        return todosAutores;
    }

    public List<String> filtra(Predicate<T> predicate){
        return ejemplares.keySet().stream()
                .filter(predicate)
                .map(Publicacion::titulo)
                .collect(Collectors.toList());
    }
    
    public List<T> ordena(){
        return ejemplares.keySet().stream()
                .sorted(Comparator.comparing(Publicacion::titulo))
                .collect(Collectors.toList());
    }
}
