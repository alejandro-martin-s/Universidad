package clases.clase_2025_09_11;

public class Caja {
    private double alto,ancho,largo;
    public Caja(double alto,double ancho,double largo){
        //constructor con todas las dimensiones
    }
    public Caja(double lon){
        //constructor para crear un cubo (las tres dimensiones iguales)

    }
    public Caja(Caja c){
        //constructor de copia para crear una caja igual que c
    }

    public double volumen(){
        return 0;//para que compile
    }
}
