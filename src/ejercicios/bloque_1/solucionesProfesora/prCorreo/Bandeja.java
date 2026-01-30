package ejercicios.bloque_1.solucionesProfesora.prCorreo;

import java.util.Date;

public class Bandeja {

    private Contacto propietario;
    private Mensaje[] mensaje;
    private int cima = -1;
    private final int N = 10;
    public Bandeja(Contacto propietario){
        mensaje = new Mensaje[N];
        this.propietario = propietario;
    }

    private int almacenado(Mensaje m){
        var pos = -1;
        int i=0;
        while (pos==-1 && i<=cima ){
            if (mensaje[i].equals(m)) pos = i;
            else i++;
        }
        return pos;
    }
    public void nuevoMensaje(Mensaje m){
        if (m.getReceptor().equals(propietario) && almacenado(m)==-1){
            cima++;
            if (cima== mensaje.length) {
                Mensaje[] copia = new Mensaje[mensaje.length+N];
                System.arraycopy(mensaje,0,copia,0,mensaje.length);
                mensaje = copia;
            }
            mensaje[cima] = m;
        }
    }
    public boolean borrarMensaje(Mensaje m){
        var pos = almacenado(m);
        if (pos!=-1){
            for (int i=pos;i<cima;i++){
                mensaje[cima]=mensaje[cima+1];
            }
            cima--;
            return true;
        }
        return false;
    }

    public boolean responder(Mensaje m,String fecha,String cuerpo){
        var pos = almacenado(m);
        if (pos!=-1 ){
            Mensaje mens = new Mensaje(propietario,m.replyTo(), fecha, "RE: "+m.getAsunto(),cuerpo);
            mens.enviar();
            return true;
        }
        return false;

    }
    public String toString(){
        String str = "Mensajes de la bandeja de "+propietario+"\n";
        if (cima!=-1){
            for (int i=0;i<=cima;i++){
                str += mensaje[i].toString()+"\n\n";
            }
        } else {
            str += "Bandeja vacía";
        }
        return str;
    }

    public Mensaje mensaje(int i){
        if (i>=0 && i<=cima) return mensaje[i];
        else return null;
    }

}
