package practicas.practica_03.matrices;

import java.util.List;
import java.util.concurrent.Callable;

public class Tarea implements Callable<Integer> {

    private final List<String> lineas;

    public Tarea(List<String> lineas) {
        this.lineas = lineas;
    }

    @Override
    public Integer call() throws Exception {
        int maximo = Integer.MIN_VALUE;
        for (String linea : lineas) {
            String[] partes = linea.trim().split("\\s+");
            for (String parte : partes) {
                if (!parte.isEmpty()) {
                    try {
                        int valor = Integer.parseInt(parte);
                        if (valor > maximo) {
                            maximo = valor;
                        }
                    } catch (NumberFormatException e) {
                        // Ignorar si no es un número
                    }
                }
            }
        }
        return maximo;
    }
}
