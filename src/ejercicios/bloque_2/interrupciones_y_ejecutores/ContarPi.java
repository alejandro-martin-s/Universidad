package ejercicios.bloque_2.interrupciones_y_ejecutores;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class ContarDigitos{
    private Map<Character,Integer> mapa = new HashMap<>();
    private int num = 0;
    public synchronized void nuevoPar(char c,int n){
        mapa.put(c,n);
        num++;
        if (num==10) notify();
    }
    public synchronized void resultado() throws InterruptedException {
        while (num<10) wait();
        System.out.println(mapa.toString());
    }
}

public class ContarPi {

    static char digitoAChar(int d){
        return (char)('0'+d);
    }
    static void contarDigito(char c,String pi,ContarDigitos contar){
        int num = 0;
        for (int i=0;i<pi.length();i++){
            if (pi.charAt(i)==c) num++;
        }
        contar.nuevoPar(c,num);
    }
    public static void main(String[] args) throws IOException, InterruptedException {
        ContarDigitos contar = new ContarDigitos();
        String pi = Files.readString(Path.of("ejercicios/bloque_2/interrupciones_y_ejecutores/ficheros_pi/pi3.txt"));
        ExecutorService ex = Executors.newFixedThreadPool(10);
        for (char car='0';car<='9'; car++){
            char finalCar = car;
            ex.execute(()->{
                contarDigito(finalCar,pi,contar);
            });
        }
        contar.resultado();
        ex.shutdown();
    }
}
