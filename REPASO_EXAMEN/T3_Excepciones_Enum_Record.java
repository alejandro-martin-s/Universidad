package REPASO_EXAMEN;

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║  TEMA 3: EXCEPCIONES PERSONALIZADAS, ENUM Y RECORD                        ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║  Conceptos: RuntimeException, checked/unchecked, enum con métodos,         ║
 * ║  record (Java 16+), interfaces funcionales                                ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║  Fuente: ComprasException, GrafoException, Elemento, CartaPapaNoel,       ║
 * ║  TipoMensaje, Mensaje, Estado, Consumer<T>, ConfiguracionSistema          ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */

import java.util.function.Consumer;

public class T3_Excepciones_Enum_Record {

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ SECCIÓN 1: EXCEPCIONES PERSONALIZADAS                                ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    /**
     * EXCEPCIÓN NO COMPROBADA (unchecked) - extends RuntimeException
     * 
     * - NO necesita ser declarada con 'throws'
     * - NO necesita ser capturada con try/catch
     * - Se usa para errores de PROGRAMACIÓN (datos inválidos, estado incorrecto)
     * 
     * PATRÓN: Siempre crear al menos 2 constructores
     */
    static class ComprasException extends RuntimeException {
        public ComprasException() {
            super(); // Sin mensaje
        }
        public ComprasException(String mensaje) {
            super(mensaje); // Con mensaje descriptivo
        }
    }

    /**
     * Ejemplo de uso de excepciones:
     * - throw → LANZAR la excepción
     * - try/catch → CAPTURAR la excepción
     */
    static void demostrarExcepciones() {
        System.out.println("═══ EXCEPCIONES PERSONALIZADAS ═══");

        // Lanzar excepción
        try {
            // Simular error de negocio
            throw new ComprasException("El cliente ya tiene una compra activa");
        } catch (ComprasException e) {
            // Capturar y manejar
            System.out.println("Error controlado: " + e.getMessage());
        }

        // IllegalArgumentException → para validar parámetros
        try {
            validarEdad(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Argumento inválido: " + e.getMessage());
        }
    }

    static void validarEdad(int edad) {
        if (edad < 0) throw new IllegalArgumentException("La edad no puede ser negativa");
        System.out.println("Edad válida: " + edad);
    }

    /*
     * ┌──────────────────────────────────────────────────────────────────┐
     * │ TIPOS DE EXCEPCIONES:                                           │
     * ├──────────────────────────────────────────────────────────────────┤
     * │ CHECKED (comprobada):                                           │
     * │   extends Exception                                             │
     * │   OBLIGATORIO try/catch o declarar throws                       │
     * │   Ejemplo: IOException, InterruptedException                    │
     * ├──────────────────────────────────────────────────────────────────┤
     * │ UNCHECKED (no comprobada):                                      │
     * │   extends RuntimeException                                      │
     * │   NO obligatorio try/catch                                      │
     * │   Ejemplo: NullPointerException, IllegalArgumentException       │
     * │   → TUS EXCEPCIONES CUSTOM DEL EXAMEN                          │
     * └──────────────────────────────────────────────────────────────────┘
     */

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ SECCIÓN 2: ENUMS - Tipos enumerados con métodos                      ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    /**
     * ENUM SIMPLE - Solo valores constantes
     * (Patrón: TipoMensaje del protocolo TIP)
     */
    enum TipoMensaje {
        REQ,    // Petición
        ACK,    // Confirmación
        CARA,   // Resultado moneda
        CRUZ    // Resultado moneda
    }

    /**
     * ENUM CON ATRIBUTOS Y MÉTODOS
     * (Patrón: Elemento del ejercicio de moléculas de agua)
     * 
     * Un enum PUEDE tener:
     * - Atributos (final)
     * - Constructor (siempre private implícitamente)
     * - Métodos personalizados
     */
    enum Elemento {
        HIDROGENO("H"),   // Llama al constructor con "H"
        OXIGENO("O");     // Llama al constructor con "O"

        private final String simbolo; // Atributo de cada valor

        // Constructor del enum (siempre privado)
        Elemento(String simbolo) {
            this.simbolo = simbolo;
        }

        // Método público del enum
        public String getSimbolo() {
            return simbolo;
        }
    }

    /**
     * ENUM CON MÚLTIPLES VALORES
     * (Patrón: Estado de la máquina de estados del protocolo TIP)
     */
    enum Estado {
        ESPERO_REQ,     // Estado 0
        ENVIO_ACK,      // Estado 1
        ENVIO_REQ,      // Estado 2
        ESPERO_ACK,     // Estado 3
        CONTENCION,     // Estado 4
        FINALIZACION,   // Estado 5
        SOY_LIDER,
        NO_SOY_LIDER
    }

    static void demostrarEnums() {
        System.out.println("\n═══ ENUMS ═══");

        // Usar enum simple
        TipoMensaje tipo = TipoMensaje.REQ;
        System.out.println("Tipo: " + tipo);

        // Usar enum con métodos
        Elemento h = Elemento.HIDROGENO;
        System.out.println("Elemento: " + h + " → Símbolo: " + h.getSimbolo());

        // Comparar enums (siempre con == , NO con equals)
        if (h == Elemento.HIDROGENO) {
            System.out.println("Es hidrógeno! ✓");
        }

        // Recorrer todos los valores de un enum
        System.out.println("Todos los estados:");
        for (Estado e : Estado.values()) {
            System.out.println("  - " + e.name() + " (ordinal: " + e.ordinal() + ")");
        }
    }

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ SECCIÓN 3: RECORD (Java 16+) - Clases de datos inmutables            ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    /**
     * RECORD → Clase inmutable que genera automáticamente:
     * - Constructor con todos los campos
     * - Métodos de acceso (nombre() → no getNombre())
     * - equals() y hashCode()
     * - toString()
     * 
     * EQUIVALE A escribir toda una clase con private final + constructor + getters + equals + hashCode + toString
     * 
     * (Patrón: CartaPapaNoel, Mensaje del protocolo TIP)
     */
    record CartaPapaNoel(String nombre, String regalo) {
        // ¡Eso es TODO! Java genera automáticamente:
        // - Constructor: new CartaPapaNoel("Ana", "muñeca")
        // - Accesores: carta.nombre(), carta.regalo()
        // - equals/hashCode basados en ambos campos
        // - toString: CartaPapaNoel[nombre=Ana, regalo=muñeca]
    }

    record Mensaje(TipoMensaje tipo, int emisor) {
        // Se puede sobreescribir toString si queremos formato custom
        @Override
        public String toString() {
            return "[" + tipo + " de nodo " + emisor + "]";
        }
    }

    // Record con información adicional (composición de records)
    record MensajeExtendido(Mensaje mensaje, int idVecino) {
        @Override
        public String toString() {
            return mensaje + " vía canal " + idVecino;
        }
    }

    static void demostrarRecords() {
        System.out.println("\n═══ RECORDS ═══");

        CartaPapaNoel carta = new CartaPapaNoel("Ana", "un tren de madera");
        System.out.println("Carta: " + carta);
        System.out.println("Nombre: " + carta.nombre()); // ← Sin 'get', solo .nombre()
        System.out.println("Regalo: " + carta.regalo());

        Mensaje msg = new Mensaje(TipoMensaje.REQ, 0);
        System.out.println("Mensaje: " + msg);

        MensajeExtendido msgExt = new MensajeExtendido(msg, 2);
        System.out.println("Extendido: " + msgExt);

        // equals funciona automáticamente
        CartaPapaNoel carta2 = new CartaPapaNoel("Ana", "un tren de madera");
        System.out.println("Cartas iguales? " + carta.equals(carta2)); // → true
    }

    // ╔════════════════════════════════════════════════════════════════════════╗
    // ║ SECCIÓN 4: INTERFACES FUNCIONALES                                     ║
    // ║ (Patrón: Consumer, Runnable, Callable, Comparator, ConfigSistema)     ║
    // ╚════════════════════════════════════════════════════════════════════════╝

    /**
     * INTERFAZ FUNCIONAL → Tiene UN SOLO método abstracto
     * Se puede implementar con una expresión lambda (→)
     */

    // Interfaz funcional personalizada
    @FunctionalInterface
    interface ConfiguracionSistema {
        void inicio(String panel); // Un solo método abstracto
    }

    /*
     * ┌──────────────────────────────────────────────────────────────────┐
     * │ INTERFACES FUNCIONALES DE JAVA:                                 │
     * ├──────────────────────────────────────────────────────────────────┤
     * │ Runnable        → void run()           → Acción sin args        │
     * │ Consumer<T>     → void accept(T t)     → Acción con 1 arg       │
     * │ Supplier<T>     → T get()              → Producir un valor      │
     * │ Function<T,R>   → R apply(T t)         → Transformar T→R        │
     * │ Predicate<T>    → boolean test(T t)    → Evaluar condición      │
     * │ Comparator<T>   → int compare(T a,T b) → Comparar dos objetos   │
     * │ Callable<V>     → V call()             → Como Runnable + retorno│
     * └──────────────────────────────────────────────────────────────────┘
     */

    static void demostrarInterfacesFuncionales() {
        System.out.println("\n═══ INTERFACES FUNCIONALES Y LAMBDAS ═══");

        // Consumer<T>: recibe un argumento, no devuelve nada
        Consumer<String> imprimir = texto -> System.out.println("  → " + texto);
        imprimir.accept("Hola desde Consumer!");

        // Interfaz funcional propia con lambda
        ConfiguracionSistema config = panel -> {
            System.out.println("  Iniciando sistema con panel: " + panel);
        };
        config.inicio("Panel Principal");

        // Runnable con lambda (se usa mucho para crear hebras)
        Runnable tarea = () -> System.out.println("  Ejecutando tarea...");
        tarea.run();

        // Referencia a método (::) → equivale a lambda
        Consumer<String> imprimir2 = System.out::println; // equivale a: s -> System.out.println(s)
        imprimir2.accept("  Usando referencia a método!");
    }

    // ╔═══════════════════════════════════════════════════════════════════╗
    // ║ SECCIÓN 5: INTERFAZ LISTENER (Patrón Observer)                   ║
    // ║ (Patrón: TipListener del proyecto 2)                             ║
    // ╚═══════════════════════════════════════════════════════════════════╝

    /**
     * PATRÓN OBSERVER/LISTENER
     * 
     * 1. Definir interfaz con métodos de notificación
     * 2. La clase observable mantiene una lista de listeners
     * 3. Cuando ocurre un evento, notifica a todos los listeners
     * 
     * Esto SEPARA la lógica del protocolo de la interfaz gráfica.
     */
    interface EventoListener {
        void mensajeEnviado(String mensaje, int emisor);
        void mensajeRecibido(String mensaje, int receptor);
        void cambioEstado(String estado, int nodo);
    }

    // Clase que notifica a los listeners
    static class NodoEjemplo {
        private final java.util.List<EventoListener> listeners = new java.util.ArrayList<>();

        // Registrar listener
        public void addListener(EventoListener listener) {
            listeners.add(listener);
        }

        // Notificar a TODOS los listeners
        private void notificar(String msg) {
            for (EventoListener l : listeners) {
                l.mensajeEnviado(msg, 0);
            }
        }

        public void hacerAlgo() {
            System.out.println("  Nodo hace algo...");
            notificar("Operación completada");
        }
    }

    // ═══════════════════════════════════════════════════════════════════════
    // MAIN
    // ═══════════════════════════════════════════════════════════════════════

    public static void main(String[] args) {
        System.out.println("╔═══════════════════════════════════════════════════╗");
        System.out.println("║  TEMA 3: EXCEPCIONES, ENUM, RECORD, LAMBDAS     ║");
        System.out.println("╚═══════════════════════════════════════════════════╝\n");

        demostrarExcepciones();
        demostrarEnums();
        demostrarRecords();
        demostrarInterfacesFuncionales();

        // Patrón Listener/Observer
        System.out.println("\n═══ PATRÓN LISTENER ═══");
        NodoEjemplo nodo = new NodoEjemplo();
        // Implementar listener con clase anónima
        nodo.addListener(new EventoListener() {
            @Override
            public void mensajeEnviado(String msg, int emisor) {
                System.out.println("  [Listener] Mensaje enviado: " + msg);
            }
            @Override
            public void mensajeRecibido(String msg, int receptor) { }
            @Override
            public void cambioEstado(String estado, int nodo) { }
        });
        nodo.hacerAlgo();
    }
}
