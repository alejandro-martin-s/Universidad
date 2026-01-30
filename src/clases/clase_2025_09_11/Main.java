package clases.clase_2025_09_11;

import java.util.Arrays;
import java.util.Random;
public class Main {

    public static void hanoi(int n,char origen,char destino,char auxiliar){
        if (n==1){
            System.out.println("Mueve un disco de "+origen+" a "+destino);
        } else{//n>1
            hanoi(n-1,origen,auxiliar,destino);
            System.out.println("Mueve un disco de "+origen+" a "+destino);
            hanoi(n-1,auxiliar,destino,origen);
        }
    }
    public static int fibnacciIter(int n){
        if (n==0) return 0;
        else{
            int fibn1 = 0;
            int fibn = 1;
            int i = 1;
            while (i<n){
                int aux = fibn1;
                fibn1 = fibn;
                fibn = aux + fibn1;
                i++;
            }
            return fibn;
        }
    }



    public static int fibonacciRec(int n){
        if (n==0||n==1) return n;//caso base
        else{
            return fibonacciRec(n-1)+fibonacciRec(n-2);
        }
    }
    public static void main(String[] args) {
        /*
        System.out.println(fibnacciIter(5));
        //System.out.println("Hello world!");

        //hanoi(3,'A','B','C');
        Random r = new Random();
        int[] vector = new int[10];
        for (int i=0;i<vector.length;i++){
            vector[i]=r.nextInt(10);
        }
        for (int i=0;i<vector.length;i++){
            System.out.print(vector[i]+" ");
        }
        int suma = 0;
        for (int v: vector){
           suma += v;
        }
        int[] vector2 =new int[10];
        //vector2 = vector;
        System.arraycopy(vector,0,vector2,0,vector.length);

        System.out.println(vector[10]);
        System.out.println(Arrays.toString(vector));

         */
       /* String str1 = new String("Hola");
        String str2 = new String("Hola");
        System.out.println(str1.equals(str2));
        */
        Punto p1 = new Punto();
        Punto p2 = new Punto(2,3);
        Punto p3 = new Punto(1);
        p1.imprimir();
        p2.imprimir();
        p1.trasladar(2,5);
        p1.imprimir();
        Racional r = new Racional(1,0);


    }

}