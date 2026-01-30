package ejercicios.bloque_2.ejercicios;
import java.util.Random;

import static ejercicios.bloque_2.transparencias.Hebras.*;
class Tenedor{
    private int id;
    private boolean enUso = false;

    public Tenedor(int id){
        this.id = id;
    }
    
    public synchronized void cogeTenedor(int idF) throws InterruptedException{
        while(enUso){
            wait();
        }
        enUso = true;
        System.out.println("Filósofo " + idF + " coge tenedor " + id);
    }
    
    public synchronized void sueltaTenedor(int idF){
        enUso = false;
        System.out.println("Filósofo " + idF + " suelta tenedor " + id);
        notifyAll();
    }
}
public class Filosofos {
    public static void main(String[] args) {
        int F = 5;
        Random r = new Random();
        Tenedor[] tenedor = new Tenedor[F];
        for (int i=0;i< tenedor.length; i++)
            tenedor[i] = new Tenedor(i);
        for (int i=0;i<F;i++){
            int finalI = i;
            thread(()->{
                while(true){
                    try {
                        Thread.sleep(r.nextInt(200)); //filosofo i pensando
                        System.out.println("Filósofo " + finalI + " tiene hambre");
                        
                        // Evitar deadlock: orden de adquisición
                        // Los filósofos pares cogen primero izquierdo, impares primero derecho
                        if(finalI % 2 == 0){
                            tenedor[finalI].cogeTenedor(finalI);
                            tenedor[(finalI+1)%F].cogeTenedor(finalI);
                        } else {
                            tenedor[(finalI+1)%F].cogeTenedor(finalI);
                            tenedor[finalI].cogeTenedor(finalI);
                        }
                        
                        System.out.println("Filósofo " + finalI + " está comiendo");
                        Thread.sleep(r.nextInt(100)); //filosofo i comiendo
                        
                        tenedor[(finalI+1)%F].sueltaTenedor(finalI);
                        tenedor[finalI].sueltaTenedor(finalI);
                        System.out.println("Filósofo " + finalI + " termina de comer y vuelve a pensar");

                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            });
        }
    }

}