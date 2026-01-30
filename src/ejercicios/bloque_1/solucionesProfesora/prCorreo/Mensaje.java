package ejercicios.bloque_1.solucionesProfesora.prCorreo;

import java.util.Date;

public class Mensaje {
    private Contacto emisor,receptor;
    private String fecha;
    private String asunto,cuerpo;

    public Mensaje(Contacto emisor,Contacto receptor,String fecha,String asunto, String cuerpo){
        this.emisor = emisor;
        this.receptor = receptor;
        this.fecha = fecha;
        this.asunto = asunto;
        this.cuerpo = cuerpo;
    }

    public Contacto getEmisor() {
        return emisor;
    }

    public Contacto getReceptor() {
        return receptor;
    }

    public String getAsunto() {
        return asunto;
    }

    public String getFecha() {
        return fecha;
    }

    public String getCuerpo() {
        return cuerpo;
    }


    public Contacto replyTo(){
        return emisor;
    }
    public String toString(){
        return "From: "+emisor+"\nTo: "+receptor+ "\nReplyTo: "+receptor+"\nDate "+fecha+ "\nSubject: "+asunto+"\n"+
                (cuerpo.indexOf('\n')!=-1?cuerpo.substring(0,cuerpo.indexOf('\n'))+"...":cuerpo);
    }

    public boolean equals(Object o){
        if (o==this) return true;
        if (o==null||o.getClass()!=this.getClass()) return false;
        Mensaje m = (Mensaje) o;
        return m.emisor.equals(emisor) && m.fecha.equals(fecha);
    }

    public void enviar(){
        System.out.println("Enviando mensaje ....\n"+ this);
        this.receptor.bandeja().nuevoMensaje(this);
    }
}
