package ejercicios.bloque_2.ejercicios;

import java.util.Random;
import static ejercicios.bloque_2.transparencias.Hebras.*;
class Coche extends Thread{
    private Random r = new Random();
    private final int C;
    private int pasajerosAbordo = 0;
    private boolean viajando = false;
    
    public Coche(int C){
        this.C = C; //Capacidad
    }

    public synchronized void nuevoPasajero(int id) throws InterruptedException{
        // CS-P1: Pasajero no sube si el coche está lleno o viajando
        while(pasajerosAbordo >= C || viajando){
            wait();
        }
        
        pasajerosAbordo++;
        System.out.println("👤 Pasajero " + id + " sube al coche (" + pasajerosAbordo + "/" + C + ")");
        
        if(pasajerosAbordo == C){
            System.out.println("✅ Coche lleno. Notificando al coche...");
            notifyAll(); // Avisar al coche que está lleno
        }
        
        // CS-P2: Pasajero no baja hasta el fin del viaje
        while(viajando){
            wait();
        }
        
        System.out.println("🚶 Pasajero " + id + " baja del coche");
    }

    public synchronized void esperoLleno() throws InterruptedException{
        // CS-C1: Coche no viaja hasta todos asientos ocupados
        while(pasajerosAbordo < C){
            wait();
        }
        System.out.println("🎢 Coche lleno. Iniciando viaje...");
        viajando = true;
    }

    public synchronized void finViaje(){
        System.out.println("🏁 Viaje terminado. Pasajeros pueden bajar.");
        viajando = false;
        pasajerosAbordo = 0;
        notifyAll(); // Despertar a los pasajeros para que bajen y nuevos para que suban
    }

    @Override
    public void run() {
        while (true){
            try {
                this.esperoLleno();
                Thread.sleep(r.nextInt(2000) + 1000); // Viaje dura 1-3 segundos
                this.finViaje();
                Thread.sleep(500); // Pausa entre viajes
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
public class MontanaRusa {
    public static void main(String[] args) {
        Random r = new Random();
        int C = 5;
        int NumPas = 15;
        Coche coche = new Coche(C);
        coche.start();
        for (int i = 0;i<NumPas; i++){
            int finalI = i;
            thread(()->{
                while (true){
                    try {
                        Thread.sleep(r.nextInt(200));
                        coche.nuevoPasajero(finalI);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            });
        }
    }
}