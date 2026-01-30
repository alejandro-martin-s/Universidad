package ejercicios.bloque_2.ejercicios;
import java.util.Random;

import static ejercicios.bloque_2.transparencias.Hebras.*;
class ControlBarca{
    private int androidAbordo = 0;
    private int iphoneAbordo = 0;
    private boolean viajando = false;
    private final int CAPACIDAD = 4;
    
    // Verifica si puede subir un estudiante Android sin violar la restricción
    private boolean puedeSubirAndroid(){
        int totalAbordo = androidAbordo + iphoneAbordo;
        if(totalAbordo >= CAPACIDAD || viajando) return false;
        
        // No puede haber 1 Android con 3 iPhone
        int androidDespues = androidAbordo + 1;
        int iphoneDespues = iphoneAbordo;
        if(totalAbordo == CAPACIDAD - 1){ // Se llena
            return !(androidDespues == 1 && iphoneDespues == 3);
        }
        return true;
    }
    
    // Verifica si puede subir un estudiante iPhone sin violar la restricción
    private boolean puedeSubirIphone(){
        int totalAbordo = androidAbordo + iphoneAbordo;
        if(totalAbordo >= CAPACIDAD || viajando) return false;
        
        // No puede haber 3 Android con 1 iPhone
        int androidDespues = androidAbordo;
        int iphoneDespues = iphoneAbordo + 1;
        if(totalAbordo == CAPACIDAD - 1){ // Se llena
            return !(androidDespues == 3 && iphoneDespues == 1);
        }
        return true;
    }
    
    public synchronized void android(int id) throws InterruptedException{
        // Esperar hasta poder subir
        while(!puedeSubirAndroid()){
            wait();
        }
        
        androidAbordo++;
        System.out.println("🤖 Estudiante Android " + id + " sube a la barca (Android:" + androidAbordo + ", iPhone:" + iphoneAbordo + ")");
        
        if(androidAbordo + iphoneAbordo == CAPACIDAD){
            System.out.println("⛵ Estudiante Android " + id + " es el último. ¡Manejando la barca!");
            viajando = true;
            viaje();
            androidAbordo = 0;
            iphoneAbordo = 0;
            viajando = false;
            System.out.println("⚓ Barca llega. Todos bajan.");
            notifyAll();
        }
    }
    
    public synchronized void iphone(int id) throws InterruptedException{
        // Esperar hasta poder subir
        while(!puedeSubirIphone()){
            wait();
        }
        
        iphoneAbordo++;
        System.out.println("🍎 Estudiante iPhone " + id + " sube a la barca (Android:" + androidAbordo + ", iPhone:" + iphoneAbordo + ")");
        
        if(androidAbordo + iphoneAbordo == CAPACIDAD){
            System.out.println("⛵ Estudiante iPhone " + id + " es el último. ¡Manejando la barca!");
            viajando = true;
            viaje();
            androidAbordo = 0;
            iphoneAbordo = 0;
            viajando = false;
            System.out.println("⚓ Barca llega. Todos bajan.");
            notifyAll();
        }
    }
    
    private void viaje() throws InterruptedException{
        System.out.println("🌊 Navegando...");
        Thread.sleep(1000); // Simula el viaje
    }
}
public class Barca {
    public static void main(String[] args) {
        int NA = 10;
        int NIP = 10;
        Random r = new Random();
        ControlBarca barca = new ControlBarca();
        for (int i=0; i<NA; i++){ //hebras android
            int finalI = i;
            thread(()->{
                while(true){
                    try {
                        Thread.sleep(r.nextInt(2000));
                        barca.android(finalI);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            });
        }
        for (int i=0; i<NIP; i++){
            int finalI = i;
            thread(()->{ //hebras iphones
                while(true){
                    try {
                        Thread.sleep(r.nextInt(2000));
                        barca.iphone(finalI);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            });
        }
    }
}