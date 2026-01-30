package ejercicios.bloque_1.solucionesProfesora.prAnagrama;

import java.util.Comparator;

public class SatPalabra implements Comparator<String> {
    public int compare(String str1,String str2){
        if (str1.length()==str2.length()){
            return str1.compareTo(str2);
        } else return str1.length()-str2.length();
    }
}
