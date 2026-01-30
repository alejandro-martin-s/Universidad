package clases.clase_2025_09_11;

public class Punto {
    private double x=0,y=0;//variables de instancia del objeto
   // private double y;
    public Punto(double x,double y){
        this.x = x;
        this.y = y;
    }
    public Punto(double a){
        this(a,a);
      //  this.x = this.y = a;
    }
    public Punto(){ //constructor por defecto
        this(0);
        //x = y = 0;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    private void setX(double x){
        this.x = x;
    }
    private void setY(double y){
        this.y = y;
    }
    public void trasladar(double x, double y){
        this.setX(this.x+x);

        this.setY(this.y+y);
    }

    public void imprimir(){
        System.out.println("("+x+","+y+")");
    }
}
