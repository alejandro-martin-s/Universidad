package ejercicios.bloque_1.solucionesProfesora.prCorreo;

import java.util.Date;

public class Principal {

    public static void main(String[] args) {
        Contacto juan = new Contacto("Juan Hernández","juan@uma.es");
        Contacto maria = new Contacto("María Pérez","maria@uma.es");
        Contacto sonia = new Contacto("Sonia Gálvez","sonia@gmail.com");
        Contacto gustavo = new Contacto("Gustavo Rodríguez","gustavo@gmail.com");

        //Gustavo envía el primer mensaje a Sonia convocando la reunión
        Mensaje m1 = new Mensaje(juan,sonia,new Date().toString(),"reunión","nos vemos a las 3");
       // System.out.println(m1);
        m1.enviar();
        System.out.println();
        System.out.println(sonia.bandeja());
        System.out.println();
        //Sonia le contesta
        sonia.bandeja().responder(m1,new Date().toString(),"ok, se lo digo a Gustavo y a María");
        System.out.println();
        //Sonia reenvía el mensaje a Gustavo
        Mensaje m2 = new MensajeConReplyTo(sonia,gustavo,new Date().toString(),"Fw: reunión","hemos quedado a las 3 \n confirma a juan",juan);
        m2.enviar();
        System.out.println();
        //Gustavo recibe el mensaje de sonia y responde a Juan
        gustavo.bandeja().responder(m2,new Date().toString(),"ok, a esa hora nos vemos");
        System.out.println();
        //Sonia reenvía el mensaje a María
        Mensaje m3 = new MensajeConReplyTo(sonia,maria,new Date().toString(),"Fw: reunión","hemos quedado a las 3 \n confirma a juan",juan);
        m3.enviar();
        System.out.println();
        //Gustavo recibe el mensaje de sonia y responde a Juan
        maria.bandeja().responder(m3,new Date().toString(),"ok, a esa hora nos vemos");

        //bandeja de Juan
        System.out.println();
        System.out.println();
        System.out.println(juan.bandeja());

        var m = juan.bandeja().mensaje(0);
        juan.bandeja().borrarMensaje(m);

        System.out.println();
        System.out.println();
        System.out.println(juan.bandeja());
    }



}
