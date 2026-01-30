package clases.clase_2025_10_21;

class MiHebra extends Thread {
    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Hebra " + Thread.currentThread().getName() + ": " + i);
            Thread.yield();
        }
    }
}

class MiHebraRunnable implements Runnable {
    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Hebra " + Thread.currentThread().getName() + ": " + i);
            Thread.yield();
        }
    }
}

public class Principal {
    public static void main(String[] args) throws InterruptedException {
        MiHebra h1 = new MiHebra();
        MiHebra h2 = new MiHebra();
        Thread h3 = new Thread(new MiHebraRunnable());
        Thread h4 = new Thread(new MiHebraRunnable());

        h1.start();
        h2.start();
        h3.start();
        h4.start();

        h1.join();
        h2.join();
        h3.join();
        h4.join();

        System.out.println("Hebra " + Thread.currentThread().getName() + " en ejecución");
    }
}