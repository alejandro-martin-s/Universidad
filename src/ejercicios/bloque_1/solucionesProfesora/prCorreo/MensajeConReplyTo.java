package ejercicios.bloque_1.solucionesProfesora.prCorreo;

public class MensajeConReplyTo extends Mensaje{
    private Contacto replyto;
    public MensajeConReplyTo(Contacto emisor,Contacto receptor,String fecha,String asunto, String cuerpo,Contacto replyto){
       super(emisor, receptor, fecha, asunto, cuerpo);
       this.replyto = replyto;
    }

    public String toString(){
        return "From: "+this.getEmisor()+"\nTo: "+this.getReceptor()+ "\nReplyTo: "+replyto+"\nDate "+this.getFecha()+ "\nSubject: "+this.getAsunto()+"\n"+
                (this.getCuerpo().indexOf('\n')!=-1?this.getCuerpo().substring(0,this.getCuerpo().indexOf('\n'))+"...":this.getCuerpo()) ;
    }
    @Override
    public Contacto replyTo() {
        return replyto;
    }
}
