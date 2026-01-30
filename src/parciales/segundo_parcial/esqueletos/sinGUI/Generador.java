package parciales.segundo_parcial.esqueletos.sinGUI;

import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class Generador {


    private static Set<Integer> lista = new HashSet<>();
    private static final List<String> NOMBRES = List.of(
            "Noel","Belén","Ángel","Estrella","Gabriel","María","José",
            "Noelia","Joaquín","Pablo","Natividad","Paz","Gloria","Victoria",
            "Emmanuel","Clara","Luz","Jesús","Aurora","Rocío","Carmen",
            "Ismael","Samuel","Daniel","Lucas","Mateo","Elena","Sofía",
            "Valeria","Irene","Hugo","Leo","Martina","Paula","Alba","Aitana",
            "Nicolás","David","Raquel","Sara","Javier","Marcos","Adrián",
            "Laura","Marta","Pedro","Ana"
    );

    private static final List<String> REGALOS = List.of(
            "un tren de madera",
            "una muñeca de trapo",
            "un coche teledirigido",
            "un rompecabezas",
            "un libro de cuentos",
            "un peluche de reno",
            "un juego de mesa",
            "un juego de construcciones",
            "un patinete",
            "un balón de fútbol",
            "pinturas y pinceles",
            "una caja de rotuladores",
            "un puzzle de animales",
            "un castillo de juguete",
            "unas figuras de acción",
            "una casa de muñecas",
            "una cocina de juguete",
            "un camión de bomberos",
            "un avión de juguete",
            "un robot programable",
            "un instrumento musical",
            "una guitarra infantil",
            "un teclado musical",
            "un disfraz de superhéroe",
            "un disfraz de princesa",
            "un tren eléctrico",
            "una bola del mundo",
            "un microscopio infantil",
            "un telescopio infantil",
            "una caja de magia",
            "un libro para colorear",
            "un juego de cartas",
            "un ajedrez",
            "un juego de damas",
            "una pelota saltarina",
            "un trineo",
            "unos patines",
            "un snowboard de juguete",
            "un muñeco de nieve",
            "un reno luminoso",
            "una linterna mágica",
            "una caja de experimentos",
            "un juego educativo",
            "un mapa del mundo",
            "un globo terráqueo"
    );

    private static final Random r = new Random();
    public static void limpiar(){
        lista.clear();
    }

    //asumimos que hay menos de 50 niños en la cola
    public static String nombreAleatorio() {
        int indice = r.nextInt(NOMBRES.size());
        while (lista.contains(indice)){
            indice = r.nextInt(NOMBRES.size());
        }
        lista.add(indice);
        return NOMBRES.get(indice);
    }
    public static String regaloAleatorio() {
        return REGALOS.get(r.nextInt(REGALOS.size()));
    }
}
