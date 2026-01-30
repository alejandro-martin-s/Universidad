package practicas.practica_03.agentes;

import java.util.Random;

public class Cuadricula {
    private int tam;
    private Celda[][] cuadricula;

    // Colores ANSI para imprimir
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String BLUE = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";
    public static final String BOLD = "\u001B[1m";

    public Cuadricula(int tam){
        this.tam = tam;
        cuadricula = new Celda[tam][tam];
        for (int i = 0; i < tam; i++) {
            for (int j = 0; j < tam; j++) {
                cuadricula[i][j] = new Celda();
            }
        }
    }

    private boolean enRango(Posicion pos){
        return pos.fila() >= 0 && pos.fila() < tam &&
               pos.columna() >= 0 && pos.columna() < tam;
    }

    public boolean posicionInicialAgente(int agente, Posicion pos){
        if (!enRango(pos)) return false;
        Celda c = cuadricula[pos.fila()][pos.columna()];
        synchronized (c) {
            if (c.ocupante() == 0) {
                c.nuevoOcupante(agente);
                return true;
            }
        }
        return false;
    }

    public boolean moverAgente(int agente, Posicion origen, Posicion destino){
        if (!enRango(destino)) return false;
        if (origen.equals(destino)) return true;

        Celda cOrigen = cuadricula[origen.fila()][origen.columna()];
        Celda cDestino = cuadricula[destino.fila()][destino.columna()];

        // Ordenar bloqueos para evitar deadlock
        Celda primero, segundo;
        if (origen.compareTo(destino) < 0) {
            primero = cOrigen;
            segundo = cDestino;
        } else {
            primero = cDestino;
            segundo = cOrigen;
        }

        synchronized (primero) {
            synchronized (segundo) {
                if (cOrigen.ocupante() == agente && cDestino.ocupante() == 0) {
                    cOrigen.nuevoOcupante(0);
                    cDestino.nuevoOcupante(agente);
                    return true;
                }
            }
        }
        return false;
    }

    public int[][] foto(){
        int[][] foto = new int[tam][tam];
        for (int i = 0; i < tam; i++) {
            for (int j = 0; j < tam; j++) {
                synchronized (cuadricula[i][j]) {
                    foto[i][j] = cuadricula[i][j].ocupante();
                }
            }
        }
        return foto;
    }

    public void imprimir(){
        int[][] foto = foto();
        for (int i = 0; i < tam; i++) {
            for (int j = 0; j < tam; j++) {
                int ag = foto[i][j];
                String str = (ag == 0) ? "[ ]" : "[" + color(ag) + ag + RESET + "]";
                System.out.print(str);
            }
            System.out.println();
        }
    }

    private String color(int agente) {
        switch (agente % 4) {
            case 1: return RED + BOLD;
            case 2: return GREEN + BOLD;
            case 3: return BLUE + BOLD;
            case 0: return PURPLE + BOLD; // Caso 0 real (agente 4 mod 4)
            default: return "";
        }
    }

    public int dimension(){ return tam; }
}
