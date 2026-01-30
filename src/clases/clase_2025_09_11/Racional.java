package clases.clase_2025_09_11;

public class Racional {
    //representa el racional num/den simplificado, es decir, el número 2/2 se representaría como 1/1, y el 6/8 como 3/4
    private int num;
    private int den;

    public Racional(int num,int den){
        assert(den!=0);
        System.out.println(den!=0);
        this.num = num;
        this.den = den;
    }

    public Racional(int num){
        this(num,1);
    }

    public int getDen() {
        return den;
    }

    public int getNum() {
        return num;
    }

    
    public void suma(Racional otro){
        //suma  otro a this
    }

    public void resta(Racional otro){
        //resta  otro a this
    }
    public void multiplica(Racional otro){

    }
    public void divid(Racional otro){

    }

    public void imprime(){
        //imprime en la pantalla el número
    }
}
