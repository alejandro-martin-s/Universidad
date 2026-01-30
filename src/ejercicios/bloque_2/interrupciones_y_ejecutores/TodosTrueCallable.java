package ejercicios.bloque_2.interrupciones_y_ejecutores;

import java.util.*;
import java.util.Arrays;
import java.util.Random;
import java.util.concurrent.*;

class TodosTrue implements Callable<Boolean>{
    private List<Boolean> lista;
    public TodosTrue(List<Boolean> lista){
        this.lista = lista;
    }

    @Override
    public Boolean call() throws Exception {
        for (int i=0;i<lista.size();i++)
            if (!lista.get(i)) return false;
        return true;
    }
}

public class TodosTrueCallable {
    static Callable<Boolean> todosTrue(List<Boolean> lista){
        return ()->{
            for (int i=0;i<lista.size();i++)
                if (!lista.get(i)) return false;
            return true;
        };
    }
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        Random r = new Random();
        List<Boolean> lista = new ArrayList<>();
        int longitud = r.nextInt(20);
        for (int i=0;i<longitud;i++) //lista.add(r.nextBoolean());
            lista.add(true);

        System.out.println(lista);
        ExecutorService ex = Executors.newFixedThreadPool(2);
                // new ForkJoinPool(2);
        //Future<Boolean> f1=ex.submit(todosTrue(lista.subList(0,lista.size()/2)));
        //Future<Boolean> f2=ex.submit(todosTrue(lista.subList(lista.size()/2,lista.size())));
        Future<Boolean> f1=ex.submit(new TodosTrue(lista.subList(0,lista.size()/2)));
        Future<Boolean> f2=ex.submit(new TodosTrue(lista.subList(lista.size()/2,lista.size())));
        System.out.println(f1.get()&&f2.get());

    }
}
