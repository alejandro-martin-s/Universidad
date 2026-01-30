package parciales.primer_parcial.esqueletos;

import java.util.Objects;

public class Cliente {
    private String nombre;
    private String dni;
    private boolean esVip;

    public Cliente(String nombre,String dni){

    }

    public Cliente(String nombre,String dni,boolean esVip){

    }
    public String nombre() {
        return nombre;
    }

    public String dni() {
        return dni;
    }

    public boolean esVip(){
        return esVip;
    }

    /**
     * equals teniendo el cuenta el dni
     */
    @Override
    public boolean equals(Object o) {
      return false; //modificar
    }

    @Override
    public int hashCode() {
        return 0;//modificar
    }

    @Override
    public String toString() {
        return ""; //modificar--
    }
}
