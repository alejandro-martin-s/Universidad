package parciales.segundo_parcial.esqueletos.conGUI;

import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class Generador {

    private static Set<Integer> lista = new HashSet<>();
    private static final List<String> NOMBRES = List.of(
            "Noel","Belen","Angel","Estrella","Gabriel","Maria","Jose",
            "Noelia","Joaquin","Pablo","Natividad","Paz","Gloria","Victoria",
            "Emmanuel","Clara","Luz","Jesus","Aurora","Rocio","Carmen",
            "Ismael","Samuel","Daniel","Lucas","Mateo","Elena","Sofia",
            "Valeria","Irene","Hugo","Leo","Martina","Paula","Alba","Aitana",
            "Nicolas","David","Raquel","Sara","Javier","Marcos","Adrian",
            "Laura","Marta","Pedro","Ana"
    );

    private static final List<String> REGALOS = List.of(
            "un tren de madera",
            "una muneca de trapo",
            "un coche teledirigido",
            "un rompecabezas",
            "un libro de cuentos",
            "un peluche de reno",
            "un juego de mesa",
            "un juego de construcciones",
            "un patinete",
            "un balon de futbol",
            "pinturas y pinceles",
            "una caja de rotuladores",
            "un puzzle de animales",
            "un castillo de juguete",
            "unas figuras de accion",
            "una casa de munecas",
            "una cocina de juguete",
            "un camion de bomberos",
            "un avion de juguete",
            "un robot programable",
            "un instrumento musical",
            "una guitarra infantil",
            "un teclado musical",
            "un disfraz de superheroe",
            "un disfraz de princesa",
            "un tren electrico",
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
            "un muneco de nieve",
            "un reno luminoso",
            "una linterna magica",
            "una caja de experimentos",
            "un juego educativo",
            "un mapa del mundo",
            "un globo terraqueo"
    );

    private static final Random r = new Random();

    public static void limpiar() {
        lista.clear();
    }

    public static String nombreAleatorio() {
        int indice = r.nextInt(NOMBRES.size());
        while (lista.contains(indice)) {
            indice = r.nextInt(NOMBRES.size());
        }
        lista.add(indice);
        return NOMBRES.get(indice);
    }

    public static String regaloAleatorio() {
        return REGALOS.get(r.nextInt(REGALOS.size()));
    }
}
