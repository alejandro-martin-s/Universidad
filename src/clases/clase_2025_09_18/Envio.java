package clases.clase_2025_09_18;

public class Envio extends Paquete{

    private double precio;

    public Envio(Paquete paq, double precio){
        super(paq);
        this.precio = precio;
    }
   /* public Envio(Envio e){

    }
    */
    public String toString(){
        return "Envio=("+super.toString()+","+this.precio+")";
    }
}
