package practicas.practica_03.agentes;

public class Celda {
    private int agente = 0; //agente que está en la celda, 0 = está vacía

    public void nuevoOcupante(int agente){
        this.agente = agente;
    }

    public int ocupante(){
        return agente;
    }
}
