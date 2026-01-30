package ejercicios.bloque_2.ejercicios;
import java.util.Random;

import static ejercicios.bloque_2.transparencias.Hebras.*;
class Bandeja{
    
    private final int R;
    private int racionesDisponibles;
    
    public Bandeja(int R){
        this.R = R;
        this.racionesDisponibles = R;
    }
    
    public synchronized void quieroRacion(int id) throws InterruptedException{
        while(racionesDisponibles == 0){
            wait(); // Espera si no hay raciones
        }
        racionesDisponibles--;
        System.out.println("Niño " + id + " coge una ración (quedan " + racionesDisponibles + ")");
        
        if(racionesDisponibles == 0){
            System.out.println("Niño " + id + " avisa: ¡Bandeja vacía! Despertando al pastelero...");
            notifyAll(); // Despertar al pastelero
        }
    }
    
    public synchronized void tarta() throws InterruptedException{
        while(racionesDisponibles > 0){
            wait(); // Pastelero duerme hasta que lo avisen
        }
        System.out.println("🎂 Pastelero despierta y pone nueva tarta con " + R + " raciones");
        racionesDisponibles = R;
        notifyAll(); // Despertar a los niños que esperan
    }
}
public class FiestaCumpleanos {
    public static void main(String[] args) {
        Random r = new Random();
        int N = 10;
        int R = 5;
        Bandeja bandeja = new Bandeja(5);
        for (int i=0;i<N;i++){
            int finalI = i;
            thread(()->{ //niño i
                while (true){
                    try {
                        Thread.sleep(300); // el niño i está jugando
                        bandeja.quieroRacion(finalI);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            });
        }
        thread(()->{ //pastelero
            while (true){
                try {
                    bandeja.tarta();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

    }
}