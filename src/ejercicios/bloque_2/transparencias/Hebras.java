package ejercicios.bloque_2.transparencias;

public class Hebras {

    public static Thread thread(Runnable r){
        Thread h = new Thread(r);
        h.start();
        return h;
    }
    public static Thread deamonThread(Runnable r){
        Thread h = new Thread(r);
        h.setDaemon(true);
        h.start();
        return h;
    }

    public static void log(Object str){
        System.out.println(Thread.currentThread().getName()+": "+str);
    }
}