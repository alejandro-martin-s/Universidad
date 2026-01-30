package ejercicios.bloque_1.solucionesProfesora.prAnagrama;


import java.util.*;

public class Anagrama {
    private Map<String,Set<String>> mapa;

    public Anagrama(String...lista){
        mapa = new HashMap<>();
        for (String pal:lista){
            nuevaPalabra(pal);
        }
    }

    public Anagrama(Comparator<String> c,String...lista){
        mapa = new TreeMap<>(c);
        for (String pal:lista){
            nuevaPalabra(pal);
        }
    }

    private static String signatura(String str){
        char[] strArray = str.toLowerCase().toCharArray();
        Arrays.sort(strArray);
        return new String(strArray);
    }
    public void nuevaPalabra(String str){
       str.toLowerCase();
       if (!mapa.containsKey(str)){
           Set<String> set = new HashSet<>();
           String signatura = signatura(str);
           for (String pal:mapa.keySet()){
               if (signatura(pal).equals(signatura)){
                   mapa.get(pal).add(str);
                   set.add(pal);
               }
           }
           mapa.put(str,set);
       }
    }

    public void eliminarPalabra(String str){
        str.toLowerCase();
        if (mapa.containsKey(str)){
            mapa.remove(str);
            for (String pal:mapa.keySet()){
                if (signatura(pal).equals(signatura(str))){
                    mapa.get(pal).remove(str);
                }
            }
        }
    }

    public void mostrarConsola(){
        for (String pal:mapa.keySet()){
            System.out.print(pal+" ( ");
            for (String sig:mapa.get(pal)){
                System.out.print(sig+" ");
            }
            System.out.println(")");
        }
    }
    public static void main(String[] args) {
        Anagrama anagrama = new Anagrama("sal", "ramo", "lío","amor", "cosa", "caso", "ostra", "roma",
                "astro", "mora", "olí","las", "saco","ocas","lió");
        anagrama.mostrarConsola();
        System.out.println("*Eliminamos las*");
        anagrama.eliminarPalabra("las");
        anagrama.mostrarConsola();
        System.out.println();
        System.out.println();
        Anagrama otro = new Anagrama(new SatPalabra(),"sal", "ramo", "lío","amor", "cosa", "caso", "ostra", "roma",
                "astro", "mora", "olí","las", "saco","ocas","lió");
        otro.mostrarConsola();


    }
}
