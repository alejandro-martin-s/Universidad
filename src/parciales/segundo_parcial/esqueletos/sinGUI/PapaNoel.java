package parciales.segundo_parcial.esqueletos.sinGUI;



import java.util.Random;

public class PapaNoel implements Runnable{
    private SalaPapaNoel sala;
    private Random r = new Random();
    public PapaNoel(SalaPapaNoel sala){
        this.sala = sala;
    }
    @Override
    public void run() {

        while (true) {
            try {
                CartaPapaNoel cartaPapaNoel = sala.esperoCarta();
                Thread.sleep(r.nextInt(200)); //busca el regalo en el saco
                sala.entregoRegalo(cartaPapaNoel);
            } catch (InterruptedException ie) {

            }
        }
    }
}
