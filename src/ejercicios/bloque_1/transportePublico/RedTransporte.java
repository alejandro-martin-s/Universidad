package ejercicios.bloque_1.transportePublico;

import java.util.*;
import java.util.stream.Collectors;

public class RedTransporte {
    private Grafo<Estacion> grafo;

    public RedTransporte() {
        this.grafo = new Grafo<>();
    }

    public void nuevaEstacion(Estacion e) {
        grafo.nuevoNodo(e);
    }

    public void nuevaConexion(Estacion a, Estacion b, int minutos) {
        grafo.nuevaArista(a, b, minutos);
    }

    public Set<Estacion> conexionesDirectas(Estacion e) {
        return grafo.vecinos(e).keySet();
    }

    public boolean hayRuta(Estacion origen, Estacion destino) {
        // Verificar existencia de nodos antes de iniciar BFS
        // El método vecinos lanza excepción si no existe el nodo, podemos usar eso o verificar con nodos()
        // El enunciado dice "lanzar excepción si los nodos no existen" en Grafo.
        // Aquí podemos dejar que Grafo lance la excepción si accedemos a vecinos, o comprobar antes.
        // Para ser seguros y cumplir con BFS:
        
        if (!grafo.nodos().contains(origen)) throw new GrafoException("Estación origen no existe: " + origen);
        if (!grafo.nodos().contains(destino)) throw new GrafoException("Estación destino no existe: " + destino);

        if (origen.equals(destino)) return true;

        Set<Estacion> visitados = new HashSet<>();
        Queue<Estacion> cola = new LinkedList<>();

        cola.add(origen);
        visitados.add(origen);

        while (!cola.isEmpty()) {
            Estacion actual = cola.poll();
            if (actual.equals(destino)) {
                return true;
            }

            for (Estacion vecino : grafo.vecinos(actual).keySet()) {
                if (!visitados.contains(vecino)) {
                    visitados.add(vecino);
                    cola.add(vecino);
                }
            }
        }

        return false;
    }

    public void imprimeRed() {
        grafo.mostrarGrafo();
    }

    public List<Estacion> estacionesPorZona(int zona) {
        return grafo.nodos().stream()
                .filter(e -> e.getZona() == zona)
                .collect(Collectors.toList());
    }

    public List<String> nombresOrdenados() {
        return grafo.nodos().stream()
                .map(Estacion::getNombre)
                .sorted()
                .collect(Collectors.toList());
    }

    // Método adicional requerido por el Main proporcionado
    public Map<Integer, Long> contarPorZona() {
        return grafo.nodos().stream()
                .collect(Collectors.groupingBy(Estacion::getZona, Collectors.counting()));
    }
}
