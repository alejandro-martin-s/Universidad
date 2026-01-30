package parciales.segundo_parcial.esqueletos.sinGUI;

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


    public static void parallel(Runnable a,Runnable b) {
        Thread h1 = new Thread(a);
        Thread h2 = new Thread(b);
        h1.start();
        h2.start();
        try {
            h1.join();
            h2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }
}
