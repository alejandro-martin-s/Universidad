package ejercicios.bloque_1.solucionesProfesora.prCuadrante;

import java.util.Objects;

public class Posicion {
    private int x,y;
    public Posicion(int x,int y){
        this.x = x;
        this.y = y;
    }

    public int x() {
        return x;
    }

    public int y() {
        return y;
    }

    public boolean consecutiva(Posicion p){
        return Math.abs(x-p.x)<=1 && Math.abs(y-p.y)<=1;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Posicion posicion = (Posicion) o;
        return x == posicion.x && y == posicion.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return "(" +
                 x +
                ", " + y +
                ')';
    }

}
