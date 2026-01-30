package ejercicios.bloque_1;

/**
 * Clase Pila que representa pilas acotadas de caracteres
 * implementadas con un array de caracteres.
 */
public class Pila {
    private char[] elementos;
    private int cima;
    private final int capacidad;

    /**
     * Constructor que crea una pila vacía con capacidad especificada
     * @param capacidad número máximo de elementos
     */
    public Pila(int capacidad) {
        if (capacidad <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser positiva");
        }
        this.capacidad = capacidad;
        this.elementos = new char[capacidad];
        this.cima = -1;
    }

    /**
     * Verifica si la pila está vacía
     * @return true si la pila está vacía
     */
    public boolean vacia() {
        return cima == -1;
    }

    /**
     * Verifica si la pila está llena
     * @return true si la pila está llena
     */
    public boolean llena() {
        return cima == capacidad - 1;
    }

    /**
     * Obtiene el número de elementos en la pila
     * @return número de elementos
     */
    public int tamaño() {
        return cima + 1;
    }

    /**
     * Inserta un carácter en la cima de la pila
     * @param c carácter a insertar
     * @throws RuntimeException si la pila está llena
     */
    public void push(char c) {
        if (llena()) {
            throw new RuntimeException("No se puede insertar: pila llena");
        }
        elementos[++cima] = c;
    }

    /**
     * Extrae el carácter de la cima de la pila
     * @return carácter extraído
     * @throws RuntimeException si la pila está vacía
     */
    public char pop() {
        if (vacia()) {
            throw new RuntimeException("No se puede extraer: pila vacía");
        }
        return elementos[cima--];
    }

    /**
     * Obtiene el carácter de la cima sin extraerlo
     * @return carácter en la cima
     * @throws RuntimeException si la pila está vacía
     */
    public char peek() {
        if (vacia()) {
            throw new RuntimeException("Pila vacía");
        }
        return elementos[cima];
    }

    /**
     * Vacía completamente la pila
     */
    public void vaciar() {
        cima = -1;
    }

    @Override
    public String toString() {
        if (vacia()) {
            return "Pila[]";
        }
        
        StringBuilder sb = new StringBuilder("Pila[");
        for (int i = 0; i <= cima; i++) {
            sb.append(elementos[i]);
            if (i < cima) sb.append(", ");
        }
        sb.append("] (cima: ").append(elementos[cima]).append(")");
        return sb.toString();
    }

    /**
     * Función que verifica si una cadena tiene paréntesis y corchetes balanceados
     * @param str cadena a verificar
     * @return true si está balanceada, false en caso contrario
     */
    public static boolean balanceada(String str) {
        if (str == null) {
            return true;
        }

        Pila pila = new Pila(str.length()); // Capacidad máxima: longitud de la cadena
        
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            
            // Si es un símbolo de apertura, lo apilamos
            if (c == '(' || c == '[') {
                try {
                    pila.push(c);
                } catch (RuntimeException e) {
                    return false; // Pila llena (muy improbable pero por seguridad)
                }
            }
            // Si es un símbolo de cierre, verificamos coincidencia
            else if (c == ')' || c == ']') {
                if (pila.vacia()) {
                    return false; // Símbolo de cierre sin apertura correspondiente
                }
                
                char apertura = pila.pop();
                
                // Verificar que el símbolo de cierre coincida con el de apertura
                if ((c == ')' && apertura != '(') || 
                    (c == ']' && apertura != '[')) {
                    return false; // No coinciden los símbolos
                }
            }
            // Ignoramos cualquier otro carácter (letras, números, operadores, etc.)
        }
        
        // La cadena está balanceada si la pila quedó vacía
        return pila.vacia();
    }

    // Método main para pruebas
    public static void main(String[] args) {
        System.out.println("=== PRUEBAS DE LA CLASE PILA ===");
        
        // Pruebas básicas de la pila
        Pila pila = new Pila(5);
        System.out.println("Pila inicial: " + pila);
        System.out.println("¿Está vacía? " + pila.vacia());
        
        // Insertar elementos
        pila.push('a');
        pila.push('b');
        pila.push('c');
        System.out.println("Después de push a, b, c: " + pila);
        
        // Extraer elementos
        System.out.println("Pop: " + pila.pop());
        System.out.println("Peek: " + pila.peek());
        System.out.println("Estado actual: " + pila);
        
        System.out.println("\n=== PRUEBAS DE EXPRESIONES BALANCEADAS ===");
        
        // Casos de prueba para expresiones balanceadas
        String[] expresiones = {
            "[a+b*(c+a)]",     // Balanceada
            "(a)",             // Balanceada
            "[[]]",            // Balanceada
            "[a+b*(c+a])",     // No balanceada
            "(a)(",            // No balanceada
            "[[]",             // No balanceada
            "",                // Balanceada (vacía)
            "abc",             // Balanceada (sin símbolos)
            "[(a+b)*(c-d)]",   // Balanceada
            "([)]",            // No balanceada (mal anidada)
            "((()))",          // Balanceada
            "((())",           // No balanceada
        };
        
        for (String expr : expresiones) {
            boolean resultado = balanceada(expr);
            String estado = resultado ? "✅ BALANCEADA" : "❌ NO BALANCEADA";
            System.out.printf("'%s' -> %s\n", expr, estado);
        }
    }
}