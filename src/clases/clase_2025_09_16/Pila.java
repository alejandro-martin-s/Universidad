package clases.clase_2025_09_16;

import java.util.Arrays;
import java.util.Objects;

public class Pila {
    //representa pilas acotadas de caracteres  implementadas con un array

    private char[] pila;
    private int cima = -1; //la cima de la pila

    public Pila(int N){
        //crea una pila vacía con capacidad para N caracteres
       pila = new char[N];

    }

    public boolean vacia(){
        //devuelve true sii la pila está vacía

        return cima==-1;//para que compile
    }

    public boolean llena(){
        //devuelve true sii la pila está llena
        return cima == pila.length;//para que compile
    }
    public void inserta(char c){
        //inserta c en la pila si no está llena
        cima++;
        pila[cima]=c;

    }
    public char extrae(){
        //extrae el elemento que está en la cima de la pila si no está vacía
       cima--;
       return pila[cima+1];//para que compile
    }

    public String toString(){
        return "\0";//para que compile
    }

    public boolean equals(Object o){
        return true;//para que compile
    }
    public int hashCode(){
        return 0;//para que compile
    }
}
