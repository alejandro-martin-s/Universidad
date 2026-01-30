package clases.clase_2025_09_18;

public class Pila {
    //representa pilas acotadas de caracteres  implementadas con un array

    private char[] pila;
    private int cima = -1; //la cima de la pila
    private final int N;
    public Pila(int N){
        //crea una pila vacía con capacidad para N caracteres
       pila = new char[N];
       this.N = N;

    }

    public boolean vacia(){
        //devuelve true sii la pila está vacía

        return cima==-1;//para que compile
    }

    public boolean llena(){
        //devuelve true sii la pila está llena
        return cima == pila.length-1;//para que compile
    }
    public void inserta(char c){
        //inserta c en la pila si no está llena

        cima++;
        if (cima==pila.length){
            char[] pilaAux = new char[pila.length+N];
            System.arraycopy(pila,0,pilaAux,0,pila.length);
            pila = pilaAux;
        }
        pila[cima]=c;

    }
    public char extrae(){
        //extrae el elemento que está en la cima de la pila si no está vacía
       cima--;
       return pila[cima+1];//para que compile
    }

    public String toString(){

        return String.copyValueOf(pila,0,cima+1);//para que compile
    }


    public boolean equals(Object o){
        if (o==this) return true;
        if (o==null || o.getClass()!=this.getClass()) return false;
        Pila pilaaux = (Pila) o;
        return
                this.toString().equals(pilaaux.toString());
    }
    public int hashCode(){
        return pila.toString().hashCode();//para que compile
    }
}
