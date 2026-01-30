package ejercicios.bloque_2.interrupciones_y_ejecutores;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static ejercicios.bloque_2.transparencias.Hebras.*;

public class Ejecutores {
    public static void main(String[] args) {
        Executor ex = (runnable)-> {
            //thread(runnable);//new Thread(runnable).start()
            runnable.run();
        };
        ExecutorService ex1 = Executors.newCachedThreadPool();
                //Executors.newFixedThreadPool(4);

        for (int i= 0;i<100; i++){
            int finalI = i;
            ex1.execute(()->{log("Ejecutando la tarea "+ finalI);});
        }
        ex1.shutdown();
    }
}
