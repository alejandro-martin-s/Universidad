package clases.clase_2025_09_16;

public class Principal {
    public static void main(String[] args) {
        Caja c = new Caja(1);
        System.out.println(c);
        Caja c1 = new Caja(2,1,1);
       /* if (c.equals(c1))
            System.out.println("son iguales");
        else
            System.out.println("no son iguales");
       // System.out.println(p.toString());
*/
        var p1 = new Pila(4);
        var p2 = new Pila(5);
        p1.inserta('a');
        p2.inserta('a');
        p2.inserta('b');
        if (p1.equals(p2))
            System.out.println("son iguales");
        else
            System.out.println("no son iguales");
        System.out.println(p1);
        System.out.println(p2);
        p2.extrae();
        System.out.println(p2);
        if (p1.equals(p2))
            System.out.println("son iguales");
        else
            System.out.println("no son iguales");
    }
}
