package personal;

public class Hanoi {
    
    private static int contador = 0; // Contador de movimientos

    // Versión recursiva clásica
    public static void hanoi(int n, char origen, char destino, char auxiliar) {
        if (n <= 0) return;
        if (n == 1) {
            contador++;
            System.out.printf("Movimiento %d: Mueve disco %d de %c a %c\n", 
                            contador, n, origen, destino);
        } else {
            hanoi(n - 1, origen, auxiliar, destino);
            contador++;
            System.out.printf("Movimiento %d: Mueve disco %d de %c a %c\n", 
                            contador, n, origen, destino);
            hanoi(n - 1, auxiliar, destino, origen);
        }
    }
    
    // Método para resetear contador
    public static void resetContador() {
        contador = 0;
    }

    // Versión iterativa
    public static void hanoiIterative(int n, char origen, char destino, char auxiliar) {
        if (n <= 0) return;

        java.util.Deque<Integer> src = new java.util.ArrayDeque<>();
        java.util.Deque<Integer> dst = new java.util.ArrayDeque<>();
        java.util.Deque<Integer> aux = new java.util.ArrayDeque<>();

        for (int i = n; i >= 1; i--) src.push(i);

        DequeInfo real = new DequeInfo(src, dst, aux, origen, destino, auxiliar);
        if (n % 2 == 0) real.swapDestAux();

        long totalMoves = (1L << n) - 1L;
        for (long move = 1; move <= totalMoves; move++) {
            int mod = (int)(move % 3);
            if (mod == 1) {
                moveBetweenPegs(real.src, real.dest, real.srcName, real.destName);
            } else if (mod == 2) {
                moveBetweenPegs(real.src, real.aux, real.srcName, real.auxName);
            } else {
                moveBetweenPegs(real.aux, real.dest, real.auxName, real.destName);
            }
        }
    }

    private static class DequeInfo {
        java.util.Deque<Integer> src, dest, aux;
        char srcName, destName, auxName;
        DequeInfo(java.util.Deque<Integer> s, java.util.Deque<Integer> d, java.util.Deque<Integer> a,
                  char sN, char dN, char aN) {
            src = s; dest = d; aux = a;
            srcName = sN; destName = dN; auxName = aN;
        }
        void swapDestAux() {
            java.util.Deque<Integer> tmpD = dest; dest = aux; aux = tmpD;
            char tmpN = destName; destName = auxName; auxName = tmpN;
        }
    }

    private static void moveBetweenPegs(java.util.Deque<Integer> a, java.util.Deque<Integer> b, char aName, char bName) {
        if (a.isEmpty()) {
            int disk = b.pop();
            a.push(disk);
            System.out.println("Mueve un disco de " + bName + " a " + aName);
        } else if (b.isEmpty()) {
            int disk = a.pop();
            b.push(disk);
            System.out.println("Mueve un disco de " + aName + " a " + bName);
        } else {
            int topA = a.peek();
            int topB = b.peek();
            if (topA > topB) {
                int disk = b.pop();
                a.push(disk);
                System.out.println("Mueve un disco de " + bName + " a " + aName);
            } else {
                int disk = a.pop();
                b.push(disk);
                System.out.println("Mueve un disco de " + aName + " a " + bName);
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("=== TORRES DE HANOI ===");
        
        int discos = 3;
        
        // Teoría
        long movimientosMinimos = (1L << discos) - 1;
        System.out.printf("Para %d discos se necesitan %d movimientos mínimos\n\n", 
                         discos, movimientosMinimos);
        
        // Demostración recursiva
        System.out.printf("--- SOLUCIÓN RECURSIVA PARA %d DISCOS ---\n", discos);
        resetContador();
        hanoi(discos, 'A', 'C', 'B');
        
        System.out.printf("\n✅ Completado en %d movimientos\n", contador);
        
        // Ejemplo con 4 discos (solo contar)
        int discosGrandes = 4;
        System.out.printf("\n--- CONTEO PARA %d DISCOS ---\n", discosGrandes);
        resetContador();
        hanoiSilencioso(discosGrandes, 'A', 'C', 'B');
        long esperado = (1L << discosGrandes) - 1;
        System.out.printf("Movimientos realizados: %d\n", contador);
        System.out.printf("Movimientos esperados: %d\n", esperado);
        System.out.printf("¿Correcto? %s\n", contador == esperado ? "✅ SÍ" : "❌ NO");
    }
    
    // Versión silenciosa para contar movimientos
    private static void hanoiSilencioso(int n, char origen, char destino, char auxiliar) {
        if (n <= 0) return;
        if (n == 1) {
            contador++;
        } else {
            hanoiSilencioso(n - 1, origen, auxiliar, destino);
            contador++;
            hanoiSilencioso(n - 1, auxiliar, destino, origen);
        }
    }
}