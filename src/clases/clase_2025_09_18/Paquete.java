package clases.clase_2025_09_18;

public class Paquete extends Caja{
    private double peso;
    public Paquete(double x,double y, double z, double peso){
        super(x,y,z);
        this.peso = peso;
    }
    public Paquete(Caja c,double peso){
        super(c);
        this.peso = peso;
    }

    public Paquete(Paquete paq){
        super(paq.getAlto(),paq.getAncho(),paq.getLargo());
        this.peso = paq.peso;
    }

    public String toString(){
        return "Paquete=("+ super.toString() +","+this.peso+")";
    }
}
