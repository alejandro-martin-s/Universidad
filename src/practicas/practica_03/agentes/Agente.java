package practicas.practica_03.agentes;

import java.util.Random;

public class Agente implements Runnable {
    private int id;
    private Posicion posicion;
    private Cuadricula cuadricula;
    private static Random r = new Random();

    public Agente(int id, int x, int y, Cuadricula cuadricula){
        this.id = id;
        this.posicion = new Posicion(x, y);
        this.cuadricula = cuadricula;
    }

    private Posicion nuevaPosicion(){
        int nuevaFila = Math.min(Math.max(posicion.fila() + r.nextInt(3) - 1, 0), cuadricula.dimension() - 1);
        int nuevaCol = Math.min(Math.max(posicion.columna() + r.nextInt(3) - 1, 0), cuadricula.dimension() - 1);
        return new Posicion(nuevaFila, nuevaCol);
    }

    @Override
    public void run() {
        while (true){
            Posicion npos = nuevaPosicion();
            if (cuadricula.moverAgente(id, posicion, npos)) {
                posicion = npos;
            }
            try {
                Thread.sleep(1000); // Espera 1 segundo
            } catch (InterruptedException e){
                e.printStackTrace();
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
