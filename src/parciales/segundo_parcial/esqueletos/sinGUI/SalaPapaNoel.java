package parciales.segundo_parcial.esqueletos.sinGUI;


import java.util.Random;

import static parciales.segundo_parcial.esqueletos.sinGUI.Hebras.log;

class SalaPapaNoel {
    private Random r = new Random();


    public  void entregoCartaEsperoRegalo(CartaPapaNoel carta)  throws InterruptedException {

        log("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t["+carta.nombre()+"]: quiero entregar mi carta a Papá Noel");



        log("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t["+carta.nombre()+"]: Papá Noel soy "+carta.nombre()+" quiero "+carta.regalo());



        log("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t["+carta.nombre()+"]: Gracias Papá Noel!!!");


        Thread.sleep(r.nextInt(300));

    }

    public  CartaPapaNoel esperoCarta() throws InterruptedException {



        log("[Papá Noel]: " + "...."+" quiere "+"..."+".");
        Thread.sleep(r.nextInt(300));

        return null;
    }

    public synchronized void entregoRegalo(CartaPapaNoel carta) throws InterruptedException {
        log("[Papá Noel]: entrego "+carta.regalo()+" a "+carta.nombre()+".");

        Thread.sleep(r.nextInt(300));


    }
}

