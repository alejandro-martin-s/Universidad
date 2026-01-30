package clases.clase_2025_09_18;

public class Principal {
    public static boolean estaBalanceada(String str){
        Pila pila = new Pila(5);
        int i = 0;
        boolean balanceada = true;
        while (balanceada && i<str.length()){
            var caracter = str.charAt(i);
            switch (caracter){
                case '(': pila.inserta(str.charAt(i));break;
                case '[': pila.inserta(str.charAt(i));break;
                case ')':
                    if (pila.vacia()) balanceada=false;
                    else {
                        var c = pila.extrae();
                        if (c!='(') balanceada = false;
                    }; break;
                case ']':
                    if (pila.vacia()) balanceada=false;
                    else {
                        var c = pila.extrae();
                        if (c!='[') balanceada = false;
                    }; break;
                default: break;
            }
            i++;
        }
        return balanceada && pila.vacia();
    }
    public static void main(String[] args) {
        //    Caja c = new Caja(1);
        //    System.out.println(c);
        //    Caja c1 = new Caja(2,1,1);
       /* if (c.equals(c1))
            System.out.println("son iguales");
        else
            System.out.println("no son iguales");
       // System.out.println(p.toString());
*/
  /*      var p1 = new Pila(4);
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



      //  A superObj = new A();
        Punto3D p3d = new Punto3D(1,1,1);
        Punto p = new Punto(2,3);
        p3d.trasladar(1,2,3);
        p3d.trasladar(3,4);
        p = new Punto3D(1,2,3);
        //p.trasladar(1,2,3);
        */

        Caja[] caja = new Caja[3];
        caja[0] = new Caja(1);
        caja[1] = new Paquete(caja[0],4);
        caja[2] = new Envio(new Paquete(caja[0],3),20);
        for (Caja c:caja){
            System.out.println(c);
        }

        String str = "[a+c*(b+c)]+(b+c[a+c*(b+c)]+(b+c)[a+c*(b+c)]+(b+c)[a+c*(b+c)]+(b+c))";

        System.out.println(estaBalanceada(str));
    }
}
