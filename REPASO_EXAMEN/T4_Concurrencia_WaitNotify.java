package REPASO_EXAMEN;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║  TEMA 4: CONCURRENCIA - SYNCHRONIZED, WAIT/NOTIFY, MONITORES              ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║  ¡¡¡ TEMA MÁS IMPORTANTE DEL EXAMEN !!!                                  ║
 * ║  Conceptos: synchronized, wait(), notifyAll(), Thread, Runnable,           ║
 * ║  monitores, condiciones de espera, evitar deadlocks                       ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║  Fuente: SalaPapaNoel, Coche (montaña rusa), GestorAgua, Cuadrícula      ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class T4_Concurrencia_WaitNotify {

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ CLASE UTILIDAD: Hebras (se usa en TODO el proyecto)                   ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    /**
     * Utilidades para crear hebras rápidamente.
     * MEMORIZAR: aparece en TODOS los ejercicios.
     */
    static class Hebras {
        // Crear y arrancar una hebra
        public static Thread thread(Runnable r) {
            Thread h = new Thread(r);
            h.start();
            return h;
        }

        // Crear hebra DEMONIO (se detiene cuando acaban las no-demonio)
        public static Thread daemonThread(Runnable r) {
            Thread h = new Thread(r);
            h.setDaemon(true); // ← Se muere cuando acaba el programa
            h.start();
            return h;
        }

        // Log con nombre de la hebra actual
        public static void log(String mensaje) {
            System.out.println("[" + Thread.currentThread().getName() + "] " + mensaje);
        }

        // Sleep sin try/catch
        public static void sleep(int ms) {
            try { Thread.sleep(ms); }
            catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }
    }

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ PATRÓN 1: MONITOR PRODUCTOR-CONSUMIDOR                               ║
    // ║ (Patrón: SalaPapaNoel)                                               ║
    // ║                                                                       ║
    // ║ REGLAS DE ORO:                                                        ║
    // ║ 1. synchronized en TODOS los métodos que tocan estado compartido      ║
    // ║ 2. WHILE (no if) con wait() → evitar spurious wakeups                ║
    // ║ 3. notifyAll() después de CADA cambio de estado                       ║
    // ║ 4. El wait() LIBERA el cerrojo mientras espera                        ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    /**
     * EJEMPLO 1: Sala de Papá Noel
     * 
     * Protocolo:
     * 1. Niño llega → espera turno si hay otro niño
     * 2. Niño entrega carta → desbloquea a Papá Noel
     * 3. Papá Noel lee carta → busca regalo
     * 4. Papá Noel entrega regalo → desbloquea al niño
     * 5. Niño se va → permite que entre el siguiente
     * 
     * Variables de estado:
     * - cartaEntregada: null si no hay carta, contiene la carta si niño la entregó
     * - regaloEntregado: false mientras busca, true cuando entrega
     * - hayNinoEsperando: controla exclusión mutua entre niños
     */
    static class SalaPapaNoel {
        // ══════════════════════════════════════════════════════
        // ESTADO COMPARTIDO - Solo se accede dentro de synchronized
        // ══════════════════════════════════════════════════════
        private String cartaEntregada = null;      // Carta del niño actual
        private boolean regaloEntregado = false;    // ¿Ya entregó el regalo?
        private boolean hayNinoEsperando = false;   // ¿Hay niño en la sala?

        /**
         * Método del NIÑO: entrega carta y espera regalo.
         * 
         * ESTRUCTURA CLAVE:
         * 1. while (condición) { wait(); }  → Espera hasta que se cumpla condición
         * 2. Cambiar estado
         * 3. notifyAll() → Despertar a los que esperan
         * 4. while (otra condición) { wait(); } → Esperar siguiente fase
         */
        public synchronized void entregoCartaEsperoRegalo(String nombreNino, String regalo)
                throws InterruptedException {

            // ╔═══════════════════════════════════════════════════════╗
            // ║ FASE 1: Esperar turno (exclusión mutua entre niños)  ║
            // ╚═══════════════════════════════════════════════════════╝
            while (hayNinoEsperando) {
                wait(); // ← LIBERA el cerrojo y se duerme
                // Cuando le despiertan con notifyAll(), re-adquiere el cerrojo
                // y RE-EVALÚA la condición del while
            }

            // Ahora es MI turno
            hayNinoEsperando = true;

            // ╔═══════════════════════════════════════════════════════╗
            // ║ FASE 2: Entregar carta (despertar a Papá Noel)       ║
            // ╚═══════════════════════════════════════════════════════╝
            Hebras.log("[" + nombreNino + "] Entrego mi carta: quiero " + regalo);
            cartaEntregada = nombreNino + ":" + regalo;
            regaloEntregado = false;
            notifyAll(); // ← Despertar a Papá Noel que está en esperoCarta()

            // ╔═══════════════════════════════════════════════════════╗
            // ║ FASE 3: Esperar MI regalo                            ║
            // ╚═══════════════════════════════════════════════════════╝
            while (!regaloEntregado) {
                wait(); // Dormir hasta que Papá Noel entregue el regalo
            }

            Hebras.log("[" + nombreNino + "] ¡Gracias Papá Noel!");

            // ╔═══════════════════════════════════════════════════════╗
            // ║ FASE 4: Liberar la sala para el siguiente niño       ║
            // ╚═══════════════════════════════════════════════════════╝
            hayNinoEsperando = false;
            cartaEntregada = null;
            notifyAll(); // Despertar al siguiente niño que espera turno
        }

        /**
         * Método de PAPÁ NOEL: espera carta de un niño.
         */
        public synchronized String esperoCarta() throws InterruptedException {
            // Esperar hasta que un niño entregue carta
            while (cartaEntregada == null) {
                wait();
            }
            Hebras.log("[Papá Noel] Leo la carta: " + cartaEntregada);
            return cartaEntregada;
        }

        /**
         * Método de PAPÁ NOEL: entrega regalo al niño.
         */
        public synchronized void entregoRegalo(String carta) {
            Hebras.log("[Papá Noel] Entrego regalo de: " + carta);
            regaloEntregado = true;
            notifyAll(); // ← Despertar al niño que espera su regalo
        }
    }

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ PATRÓN 2: BARRERA CON CAPACIDAD (Montaña Rusa)                       ║
    // ║                                                                       ║
    // ║ PROTOCOLO:                                                            ║
    // ║ 1. Pasajeros intentan subir → esperan si coche no disponible          ║
    // ║ 2. Cuando coche lleno (C pasajeros) → viaje empieza                   ║
    // ║ 3. Viaje termina → pasajeros bajan                                    ║
    // ║ 4. Coche vacío → nuevos pasajeros pueden subir                        ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    static class CocheMontanaRusa extends Thread {
        private final int C; // Capacidad

        private boolean pEntradaAbierta = true;     // ¿Pueden subir?
        private boolean pSalidaAbierta = false;      // ¿Pueden bajar?
        private boolean esperoLleno = true;          // Coche espera llenarse
        private boolean esperaVacio = true;          // Coche espera vaciarse

        private int numPas = 0; // Pasajeros actuales

        public CocheMontanaRusa(int capacidad) {
            this.C = capacidad;
            this.setName("Coche");
        }

        /**
         * Método del PASAJERO: subir, viajar y bajar.
         */
        public void nuevoPasajero(int id) throws InterruptedException {
            //--- SUBIR ---
            synchronized (this) {
                // Esperar a que la puerta de entrada esté abierta
                while (!pEntradaAbierta) {
                    wait();
                }

                numPas++;
                Hebras.log("Pasajero " + id + " sube. Hay " + numPas + "/" + C);

                // Si coche lleno → cerrar entrada y despertar al coche
                if (numPas == C) {
                    pEntradaAbierta = false;
                    esperoLleno = false;
                    notifyAll(); // Despertar al coche
                }

                // Esperar a que abran la puerta de salida (fin del viaje)
                while (!pSalidaAbierta) {
                    wait();
                }
            }

            //--- BAJAR ---
            Thread.sleep(200); // Simular tiempo de bajada

            synchronized (this) {
                numPas--;
                Hebras.log("Pasajero " + id + " baja. Quedan " + numPas);

                if (numPas == 0) {
                    // Coche vacío → reabrir entrada
                    pEntradaAbierta = true;
                    pSalidaAbierta = false;
                    esperaVacio = false;
                    notifyAll();
                }
            }
        }

        /**
         * El coche espera llenarse.
         */
        public synchronized void esperoLleno() throws InterruptedException {
            while (esperoLleno) { wait(); }
            Hebras.log("\t\tCoche lleno, empieza el viaje!");
            esperoLleno = true; // Reset para próximo viaje
        }

        /**
         * Fin del viaje: abrir puertas de salida y esperar vaciado.
         */
        public synchronized void finViaje() throws InterruptedException {
            pSalidaAbierta = true;
            notifyAll(); // Despertar pasajeros para que bajen
            Hebras.log("\t\tFin del viaje, puertas abiertas");

            while (esperaVacio) { wait(); }
            esperaVacio = true;
        }

        @Override
        public void run() {
            while (true) {
                try {
                    esperoLleno();
                    Thread.sleep(1500); // Simular viaje
                    finViaje();
                    Thread.sleep(500);  // Pausa entre viajes
                } catch (InterruptedException e) {
                    break;
                }
            }
        }
    }

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ PATRÓN 3: COORDINACIÓN N:M (Moléculas de agua: 2H + 1O)             ║
    // ║                                                                       ║
    // ║ PROTOCOLO:                                                            ║
    // ║ - Los átomos se encolan al llegar                                     ║
    // ║ - Cuando hay 2H + 1O → se forma molécula                             ║
    // ║ - El ÚLTIMO en llegar (que completa el trío) forma la molécula        ║
    // ║ - notifyAll() despierta a los átomos ya emparejados                   ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    static class GestorAgua {
        private final List<String> colaH = new ArrayList<>(); // Hidrógenos esperando
        private final List<String> colaO = new ArrayList<>(); // Oxígenos esperando
        private int moleculasFormadas = 0;

        /**
         * Un hidrógeno quiere formar molécula.
         * Se encola y espera hasta ser seleccionado.
         */
        public synchronized void hListo(String id) throws InterruptedException {
            Hebras.log("H" + id + " quiere formar molécula");

            colaH.add(id);         // Me encolo
            intentarFormar();      // ¿Se puede formar ya?

            // Esperar mientras siga en la cola (no fui seleccionado)
            while (colaH.contains(id)) {
                wait();
            }
            // Si llego aquí, ya fui sacado de la cola → molécula formada
        }

        /**
         * Un oxígeno quiere formar molécula.
         */
        public synchronized void oListo(String id) throws InterruptedException {
            Hebras.log("O" + id + " quiere formar molécula");

            colaO.add(id);
            intentarFormar();

            while (colaO.contains(id)) {
                wait();
            }
        }

        /**
         * Intentar formar molécula si hay suficientes átomos.
         * CLAVE: Se llama desde hListo y oListo (ya dentro de synchronized).
         */
        private void intentarFormar() {
            if (colaH.size() >= 2 && colaO.size() >= 1) {
                // Sacar los átomos de las colas
                String h1 = colaH.remove(0);
                String h2 = colaH.remove(0);
                String o  = colaO.remove(0);

                moleculasFormadas++;
                Hebras.log("¡MOLÉCULA #" + moleculasFormadas + "! H" + h1 + " + H" + h2 + " + O" + o + " = H2O");

                notifyAll(); // ← Despertar a h1, h2 y o para que salgan del while
            }
        }
    }

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ PATRÓN 4: CERROJOS ORDENADOS (evitar deadlocks)                      ║
    // ║ (Patrón: Cuadrícula del ejercicio de agentes)                        ║
    // ║                                                                       ║
    // ║ PROBLEMA: Si hebra A bloquea celda1 y quiere celda2,                  ║
    // ║           y hebra B bloquea celda2 y quiere celda1 → DEADLOCK         ║
    // ║                                                                       ║
    // ║ SOLUCIÓN: Siempre adquirir cerrojos en MISMO ORDEN                    ║
    // ║           (por ejemplo, por posición usando Comparable)                ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    static class Celda {
        private int ocupante = 0;
        public int ocupante()           { return ocupante; }
        public void nuevoOcupante(int id) { this.ocupante = id; }
    }

    static class Cuadricula {
        private final int tam;
        private final Celda[][] grid;

        public Cuadricula(int tam) {
            this.tam = tam;
            grid = new Celda[tam][tam];
            for (int i = 0; i < tam; i++)
                for (int j = 0; j < tam; j++)
                    grid[i][j] = new Celda();
        }

        /**
         * Posición inicial: sincronizar sobre UNA celda.
         */
        public boolean posicionInicial(int agente, int f, int c) {
            Celda celda = grid[f][c];
            synchronized (celda) {
                if (celda.ocupante() == 0) {
                    celda.nuevoOcupante(agente);
                    return true;
                }
            }
            return false;
        }

        /**
         * MOVER AGENTE: sincronizar sobre DOS celdas en ORDEN CONSISTENTE.
         * 
         * ¡¡¡ CLAVE PARA EVITAR DEADLOCK !!!
         * 
         * Siempre adquirir el cerrojo de la celda "menor" primero.
         * Usar compareTo de Posicion para determinar el orden.
         */
        public boolean moverAgente(int agente, int fOrig, int cOrig, int fDest, int cDest) {
            if (fDest < 0 || fDest >= tam || cDest < 0 || cDest >= tam) return false;
            if (fOrig == fDest && cOrig == cDest) return true;

            Celda celdaOrig = grid[fOrig][cOrig];
            Celda celdaDest = grid[fDest][cDest];

            // ════════════════════════════════════════════════════════
            // ORDEN DE CERROJOS: siempre menor primero
            // Si origen < destino: lock(origen), lock(destino)
            // Si destino < origen: lock(destino), lock(origen)
            // ════════════════════════════════════════════════════════
            Celda primero, segundo;
            if (fOrig < fDest || (fOrig == fDest && cOrig < cDest)) {
                primero = celdaOrig;
                segundo = celdaDest;
            } else {
                primero = celdaDest;
                segundo = celdaOrig;
            }

            synchronized (primero) {        // Lock 1 (siempre el "menor")
                synchronized (segundo) {    // Lock 2 (siempre el "mayor")
                    if (celdaOrig.ocupante() == agente && celdaDest.ocupante() == 0) {
                        celdaOrig.nuevoOcupante(0);
                        celdaDest.nuevoOcupante(agente);
                        return true;
                    }
                }
            }
            return false;
        }

        /**
         * Foto consistente de la cuadrícula.
         */
        public int[][] foto() {
            int[][] f = new int[tam][tam];
            for (int i = 0; i < tam; i++)
                for (int j = 0; j < tam; j++)
                    synchronized (grid[i][j]) {
                        f[i][j] = grid[i][j].ocupante();
                    }
            return f;
        }

        public int dimension() { return tam; }
    }

    /*
     * ╔════════════════════════════════════════════════════════════════════════╗
     * ║ RESUMEN: REGLAS DE CONCURRENCIA PARA EL EXAMEN                       ║
     * ╠════════════════════════════════════════════════════════════════════════╣
     * ║                                                                       ║
     * ║ 1. synchronized → Solo UNA hebra ejecuta el método a la vez           ║
     * ║                                                                       ║
     * ║ 2. wait() →                                                           ║
     * ║    - Solo se llama DENTRO de synchronized                             ║
     * ║    - LIBERA el cerrojo                                                ║
     * ║    - La hebra se DUERME                                               ║
     * ║    - SIEMPRE dentro de while (NUNCA if)                               ║
     * ║                                                                       ║
     * ║ 3. notifyAll() →                                                      ║
     * ║    - Despierta a TODAS las hebras esperando en ese objeto             ║
     * ║    - Las hebras re-evalúan su condición while                         ║
     * ║    - Solo se llama DENTRO de synchronized                             ║
     * ║    - Preferir notifyAll() sobre notify()                              ║
     * ║                                                                       ║
     * ║ 4. Deadlock → Dos hebras se esperan mutuamente                        ║
     * ║    EVITAR: Adquirir cerrojos siempre en el MISMO ORDEN                ║
     * ║                                                                       ║
     * ║ 5. InterruptedException →                                             ║
     * ║    - SIEMPRE capturar                                                 ║
     * ║    - Restaurar flag: Thread.currentThread().interrupt()                ║
     * ║                                                                       ║
     * ╚════════════════════════════════════════════════════════════════════════╝
     */

    // ═══════════════════════════════════════════════════════════════════════
    // MAIN - Demostración de los 3 patrones
    // ═══════════════════════════════════════════════════════════════════════

    public static void main(String[] args) throws InterruptedException {
        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║  TEMA 4: CONCURRENCIA - SYNCHRONIZED / WAIT/NOTIFY  ║");
        System.out.println("╚══════════════════════════════════════════════════════╝\n");

        // --- DEMO 1: Papá Noel ---
        System.out.println("═══ PATRÓN 1: SALA DE PAPÁ NOEL ═══");
        SalaPapaNoel sala = new SalaPapaNoel();
        Random r = new Random();

        // Hebra de Papá Noel
        Hebras.thread(() -> {
            try {
                for (int i = 0; i < 3; i++) { // Atender 3 niños
                    String carta = sala.esperoCarta();
                    Thread.sleep(200); // Buscar regalo
                    sala.entregoRegalo(carta);
                }
            } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        });

        // 3 niños
        for (int i = 0; i < 3; i++) {
            int id = i;
            Hebras.thread(() -> {
                try {
                    Thread.sleep(r.nextInt(500));
                    sala.entregoCartaEsperoRegalo("Niño" + id, "juguete" + id);
                } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            });
        }

        Thread.sleep(4000); // Esperar a que terminen

        // --- DEMO 2: Moléculas de agua ---
        System.out.println("\n═══ PATRÓN 3: MOLÉCULAS DE AGUA ═══");
        GestorAgua gestor = new GestorAgua();

        // 4 hidrógenos
        for (int i = 0; i < 4; i++) {
            int id = i;
            Hebras.thread(() -> {
                try {
                    Thread.sleep(r.nextInt(500));
                    gestor.hListo(String.valueOf(id));
                } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            });
        }
        // 2 oxígenos
        for (int i = 0; i < 2; i++) {
            int id = i;
            Hebras.thread(() -> {
                try {
                    Thread.sleep(r.nextInt(700));
                    gestor.oListo(String.valueOf(id));
                } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            });
        }

        Thread.sleep(5000);
        System.out.println("\n✓ Fin de las demos de concurrencia");
    }
}
