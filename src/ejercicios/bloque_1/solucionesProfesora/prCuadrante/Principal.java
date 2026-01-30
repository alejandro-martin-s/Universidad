package ejercicios.bloque_1.solucionesProfesora.prCuadrante;

public class Principal {

    public static void main(String[] args) {
        char[][] cuad1={ {' ',' ','*','*','*','*'},
                {'*',' ',' ','*',' ','*'},
                {' ','*',' ','*','*',' '},
                {'*',' ',' ',' ',' ','*'},
                {'*',' ','*','*',' ','*'},
                {'*',' ',' ',' ',' ',' '} };
        char[][] cuad2={ {'~','~','+','+','+','+'},
                {'+','~','~','+','~','+'},
                {'~','+','~','+','+','~'},
                {'+','~','~','~','~','+'},
                {'+','~','+','+','~','+'},
                {'+','~','~','~','~','~'} };
        Cuadrante cuadrante;
        cuadrante = new Laberinto(cuad1,new Posicion(0,0),new Posicion(5,5));
        Posicion[] c1 = {new Posicion(0,0),new Posicion (0,1),new Posicion(1,1),
                new Posicion(1,2),new Posicion(2,2),new Posicion(3,2),new Posicion(3,3),
                new Posicion(3,4),new Posicion(4,4),new Posicion(5,4),new Posicion(5,5)};
        Camino cam1 = new Camino(c1);
        System.out.println("El camino "+ cam1 + (cuadrante.esSolucion(cam1)?"":" no")+
                " es correcto en el laberinto");

        Posicion[] c2 = {new Posicion(0,0),new Posicion (0,1),new Posicion(1,1),
                new Posicion(1,2),new Posicion(2,2),new Posicion(3,2),new Posicion(3,1),
                new Posicion(4,1),new Posicion(5,1),new Posicion(5,2),new Posicion(5,3),
                new Posicion(5,4),new Posicion(5,5)};
        Camino cam2 = new Camino(c2);
        System.out.println("El camino "+ cam2 + (cuadrante.esSolucion(cam2)?"":" no")+
                " es correcto en el laberinto");
        Posicion[] c3 = {new Posicion (0,1),new Posicion(1,1),new Posicion(1,2),
                new Posicion(2,2),new Posicion(3,2),new Posicion(3,1),new Posicion(4,1),
                new Posicion(5,1),new Posicion(5,2),new Posicion(5,3),new Posicion(5,4),
                new Posicion(5,5)};
        Camino cam3 = new Camino(c3);
        System.out.println("El camino "+ cam3 + (cuadrante.esSolucion(cam3)?"":" no")+
                " es correcto en el laberinto");

        cuadrante = new RegionMaritima(cuad2);
        Posicion[] c4 = {new Posicion(0,2),new Posicion(0,3)};
        Camino cam4 = new Camino(c4);
        System.out.println("El camino "+ cam4 + (cuadrante.esSolucion(cam4)?"":" no")+
                " es correcto en la región marítima");
        Posicion[] c5 = {new Posicion(0,3),new Posicion(1,3)};
        Camino cam5 = new Camino(c5);
        System.out.println("El camino "+ cam5 + (cuadrante.esSolucion(cam5)?"":" no")+
                " es correcto en la región marítima ");
        Posicion[] c6 = {new Posicion(0,2),new Posicion(0,3),new Posicion(1,3)};
        Camino cam6 = new Camino(c6);
        System.out.println("El camino "+ cam6 + (cuadrante.esSolucion(cam6)?"":" no")+
                " es correcto en la región marítima ");


    }
}
