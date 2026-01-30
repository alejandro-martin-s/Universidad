package clases.clase_2025_09_18;

public class Punto3D extends Punto{
    private double z; //(x-Punto,y-Punto,z-Punto3D)

    public Punto3D(double x, double y, double z){
        super(x,y);
        this.z=z;
    }
    public void trasladar(double x,double y,double z){
        super.trasladar(x,y);
        this.z += z;
    }


}
