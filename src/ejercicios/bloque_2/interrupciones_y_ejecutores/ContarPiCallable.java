package ejercicios.bloque_2.interrupciones_y_ejecutores;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.concurrent.*;
import java.util.*;

class ContarDigito implements Callable<Integer>{
    private String pi;
    private char d;
    public ContarDigito(String pi,char d){
        this.pi = pi;
        this.d = d;
    }

    @Override
    public Integer call() throws Exception {
        int num =0;
        for (int i=0;i<pi.length(); i++){
            if (pi.charAt(i)==d) num++;
        }
        return num;
    }
}

public class ContarPiCallable {

    public static void main(String[] args) throws IOException, ExecutionException, InterruptedException {
        Map<Character,Integer> mapa = new HashMap<>();
        String pi = Files.readString(Path.of("ejercicios/bloque_2/interrupciones_y_ejecutores/ficheros_pi/pi.txt"));
        ExecutorService ex = new ForkJoinPool(5);
        List<Callable<Integer>> listaCallables = new ArrayList<>();
        for (char c='0';c<='9';c++)
            listaCallables.add(new ContarDigito(pi,c));
        List<Future<Integer>> futures = ex.invokeAll(listaCallables);
        for (char c='0';c<='9';c++){
            mapa.put(c,futures.remove(0).get());
        }
        /*
        List<Future<Integer>> lista = new ArrayList<>();
        for (char c='0';c<='9';c++)
            lista.add(ex.submit(new ContarDigito(pi,c)));
        for (char c='0';c<='9';c++){
            mapa.put(c,lista.remove(0).get());
        }

         */
        System.out.println(mapa);
    }
}
