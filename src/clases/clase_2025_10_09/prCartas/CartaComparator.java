package clases.clase_2025_10_09.prCartas;

import java.util.Comparator;

public class CartaComparator implements Comparator<Carta> {
    @Override
    public int compare(Carta o1, Carta o2) {
        return -o1.compareTo(o2);
    }
}
