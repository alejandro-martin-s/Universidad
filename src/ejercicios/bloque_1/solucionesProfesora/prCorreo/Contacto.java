package ejercicios.bloque_1.solucionesProfesora.prCorreo;

public class Contacto {
    private String nombre;
    private String direccion;

    private Bandeja bandeja;
    public Contacto(String nombre,String direccion){
        if (direccion.indexOf('@')==-1)
            throw new RuntimeException("Dirección inválida: "+direccion);
        this.nombre = nombre;
        this.direccion = direccion;
        this.bandeja = new Bandeja(this);
    }

    public String direccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }


    public boolean equals(Object o){
        if (this==o) return true;
        if (o==null||o.getClass()!=this.getClass()) return false;
        Contacto c = (Contacto) o;
        return c.nombre.equals(nombre) && c.direccion.equals(direccion);
    }

    @Override
    public String toString() {
        return nombre+"<"+direccion + ">";
    }
    public Bandeja bandeja(){
        return bandeja;
    }
}
