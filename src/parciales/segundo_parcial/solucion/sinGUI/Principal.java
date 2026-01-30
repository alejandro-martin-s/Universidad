package parciales.segundo_parcial.solucion.sinGUI;

import java.util.*;


public class Principal {
    final static int N = 15;
    
    static void crearSistema(){
        new Thread(()->{

            Random r = new Random();
            SalaPapaNoel sala = new SalaPapaNoel();
            Generador.limpiar();
            
            // Crear los niños
            Nino[] rnino = new Nino[N];
            for (int i=0;i<N; i++)
                rnino[i] = new Nino(sala, Generador.nombreAleatorio(), Generador.regaloAleatorio());
            
            Thread[] nino = new Thread[N];
            for (int i = 0; i < N; i++) {
                nino[i] = new Thread(rnino[i]);
            }

            // Crear a Papá Noel
            PapaNoel rPapaNoel = new PapaNoel(sala);
            Thread papaNoel = new Thread(rPapaNoel);
            
            // Iniciar Papá Noel primero (debe estar esperando cuando lleguen los niños)
            papaNoel.start();
            
            // Iniciar los niños
            for (int i=0;i<N; i++){
                nino[i].start();
            }

        }).start();
    }

    public static void main(String[] args) throws InterruptedException {
       crearSistema();
    }
}
