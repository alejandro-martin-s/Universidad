package clases.clase_2025_09_18;

public class Caja {
    private double alto,ancho,largo;
    public Caja(double alto, double ancho, double largo){
        //constructor con todas las dimensiones
        this.alto = alto;
        this.ancho = ancho;
        this.largo = largo;
    }
    public Caja(double lon){
        //constructor para crear un cubo (las tres dimensiones iguales)
       largo = this.ancho = this.alto = lon;
    }
    public Caja(Caja c){
        //constructor de copia para crear una caja igual que c
        this.largo = c.largo;
        this.ancho = c.ancho;
        this.alto = c.alto;
    }

    public String toString(){

        return "Caja("+this.alto+","+this.largo+","+this.ancho+")";
    }

    public double getLargo() {
        return largo;
    }

    public double getAncho() {
        return ancho;
    }

    public double getAlto() {
        return alto;
    }


    public boolean equals(Object o){
        if (o==this) return true;
        if (o==null || o.getClass()!=this.getClass()) return false;
        return  ((Caja) o).alto==this.alto &&
                ((Caja) o).largo == this.largo &&
                ((Caja) o).ancho == this.ancho;
    }

    public int hashCode(){
        //c.equal(c1) => c.hashCode() == c1.hashCode()
        return
                Double.hashCode(this.alto)*
                Double.hashCode(this.ancho)*
                Double.hashCode(this.largo);
    }
    public double volumen(){

        return alto*ancho*largo;//para que compile
    }
}
