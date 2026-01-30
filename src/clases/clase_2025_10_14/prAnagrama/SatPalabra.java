package clases.clase_2025_10_14.prAnagrama;

import java.util.Comparator;

public class SatPalabra implements Comparator<String> {
    public int compare(String str1,String str2){
        if (str1.length()==str2.length()){
            return str1.compareTo(str2);
        } else return str1.length()-str2.length();
    }
}
