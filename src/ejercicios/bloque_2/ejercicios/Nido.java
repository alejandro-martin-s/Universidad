package ejercicios.bloque_2.ejercicios;
import static ejercicios.bloque_2.transparencias.Hebras.*;
import java.util.Random;
class PlatoNido{
    final int P; //capacidad del plato
    private int bichitosEnPlato = 0;
    
    public PlatoNido(int P){
        this.P = P;
    }

    public synchronized void comer(int id) throws InterruptedException{
        // CS-Bebés: No pueden comer si el plato está vacío
        while(bichitosEnPlato == 0){
            System.out.println("🐣 Bebé " + id + " pía: ¡Tengo hambre! (plato vacío)");
            wait();
        }
        
        bichitosEnPlato--;
        System.out.println("🐣 Bebé " + id + " come un bichito (quedan " + bichitosEnPlato + "/" + P + ")");
        notifyAll(); // Notificar a los padres que hay espacio
    }

    public synchronized void nuevoBichito(int id) throws InterruptedException{
        // CS-Padres: No pueden dejar bichito si el plato está lleno
        while(bichitosEnPlato >= P){
            System.out.println("🦅 Padre " + id + " espera: plato lleno (" + bichitosEnPlato + "/" + P + ")");
            wait();
        }
        
        bichitosEnPlato++;
        String nombrePadre = (id == 0) ? "Papá" : "Mamá";
        System.out.println("🦅 " + nombrePadre + " deposita un bichito (" + bichitosEnPlato + "/" + P + ")");
        notifyAll(); // Notificar a los bebés que hay comida
    }
}
public class Nido {
    public static void main(String[] args) {
        int P = 5;
        int B = 15; //num de bebés
        Random r = new Random();
        PlatoNido nido = new PlatoNido(P);
        for (int i=0;i<B;i++){
            int finalI = i;
            thread(()->{//hebras bebé
                while (true){
                    try {
                        Thread.sleep(r.nextInt(500));
                        nido.comer(finalI);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            });
        }
        for (int i=0;i<2;i++){
            int finalI = i;
            thread(()->{ //hebras papa=0 y mama=1
                while(true){
                    try {
                        Thread.sleep(r.nextInt(800) + 200); // Cazar tarda tiempo
                        nido.nuevoBichito(finalI);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            });
        }
    }
}