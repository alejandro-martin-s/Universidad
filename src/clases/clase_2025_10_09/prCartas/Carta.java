package clases.clase_2025_10_09.prCartas;

import java.util.Objects;

public class Carta implements Comparable<Carta>{
    private final Palo palo;
    private final int valor;
    public Carta(Palo palo, int valor){
        this.palo = palo;
        this.valor = valor;
    }

    public Carta(Carta c){
        this(c.palo,c.valor);
    }
    public int getValor() {
        return valor;
    }

    public Palo getPalo() {
        return palo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Carta figura = (Carta) o;
        return valor == figura.valor && palo == figura.palo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(palo, valor);
    }

    @Override
    public String toString() {
        return "(" +
                palo +
                ", " + valor +
                ')';
    }

    @Override
    public int compareTo(Carta o) {
        if (this.equals(o)) return 0;
        if (palo.compareTo(o.palo)<0) return -1;
        else if (palo.compareTo(o.palo)==0 && valor<o.valor) return -1;
        return 1;
    }
}
