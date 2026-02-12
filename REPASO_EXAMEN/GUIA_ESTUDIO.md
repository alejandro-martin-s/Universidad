# 🎯 GUÍA DE ESTUDIO - EXAMEN DE JAVA (DSDC)

## Estructura de este proyecto de repaso

Este proyecto consolida **TODOS** los conceptos de tus prácticas, proyectos y parciales
en archivos organizados por tema. Cada archivo es autocontenido y compilable.

### ORDEN RECOMENDADO DE ESTUDIO:

| # | Archivo | Tema | Tiempo |
|---|---------|------|--------|
| 1 | `T1_POO_Herencia.java` | Clases, herencia, polimorfismo, equals/hashCode | 20 min |
| 2 | `T2_Colecciones_Genericos.java` | Map, Set, List, Grafo genérico, TreeMap | 25 min |
| 3 | `T3_Excepciones_Enum_Record.java` | Excepciones custom, enum, record | 10 min |
| 4 | `T4_Concurrencia_WaitNotify.java` | synchronized, wait/notify, monitores | 30 min |
| 5 | `T5_Ejecutores_Callable.java` | ExecutorService, Callable, Future, BlockingQueue | 20 min |
| 6 | `T6_GUI_Swing.java` | JFrame, JPanel, layouts, Timer, SwingUtilities | 25 min |
| 7 | `T7_SwingWorker.java` | SwingWorker, MergeSort en background | 15 min |
| 8 | `T8_Patron_Examen_Completo.java` | Ejemplo tipo examen: recurso compartido + GUI | 30 min |

---

## CONCEPTOS CLAVE POR FRECUENCIA DE APARICIÓN:

### 🔴 APARECE SIEMPRE (Memorizar al 100%):
- `synchronized`, `wait()`, `notifyAll()` → patrón monitor
- `SwingUtilities.invokeLater()` → OBLIGATORIO para tocar la GUI desde otra hebra
- `equals()` + `hashCode()` → siempre juntos, basados en el mismo campo
- Herencia: `extends`, `super()`, `@Override`
- `Map<K,V>`, `Set<T>`, `List<T>`

### 🟡 APARECE FRECUENTEMENTE:
- `ExecutorService` + `Executors.newFixedThreadPool(n)`
- `Callable<T>` + `Future<T>` + `future.get()`
- `BlockingQueue` → comunicación entre hebras
- `SwingWorker<T,V>` → tareas largas sin congelar GUI
- `record` (Java 16+) → clases inmutables de datos
- `enum` → tipos enumerados con métodos

### 🟢 DETALLES IMPORTANTES:
- Orden de adquisición de cerrojos → evitar deadlocks
- `Comparable<T>` + `compareTo()` → para ordenar posiciones/objetos
- `Consumer<T>` → interfaz funcional para callbacks
- Hebras demonio (`setDaemon(true)`) → multiplexoras
- `Thread.currentThread().interrupt()` → manejo correcto de InterruptedException

---

## PATRONES QUE SE REPITEN EN TODOS LOS EXÁMENES:

### Patrón 1: Monitor con wait/notify
```
class RecursoCompartido {
    private boolean condicion = false;

    public synchronized void metodoProductor() {
        // modificar estado
        condicion = true;
        notifyAll();
    }

    public synchronized void metodoConsumidor() throws InterruptedException {
        while (!condicion) { wait(); }  // ← SIEMPRE while, NUNCA if
        // usar recurso
    }
}
```

### Patrón 2: GUI + Concurrencia
```
// DESDE cualquier hebra que NO sea la de Swing:
SwingUtilities.invokeLater(() -> panel.actualizar());

// NUNCA hacer operaciones largas en el hilo de Swing
// Para eso: SwingWorker
```

### Patrón 3: Estructura de programa con GUI
```
public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> crearGUI());
}

static void crearGUI() {
    JFrame ventana = new JFrame("Título");
    Panel panel = new Panel();
    ventana.setContentPane(panel);
    ventana.pack();
    ventana.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    ventana.setVisible(true);
    iniciarLogica(panel);
}
```

---

## ERRORES TÍPICOS EN EXÁMENES (EVÍTALOS):

1. ❌ Usar `if` en lugar de `while` con `wait()` → spurious wakeups
2. ❌ Olvidar `notifyAll()` después de cambiar estado
3. ❌ Modificar la GUI desde una hebra que no es la de Swing
4. ❌ Implementar `equals()` sin `hashCode()` (o viceversa)
5. ❌ No hacer copia defensiva en constructores con arrays/colecciones
6. ❌ Olvidar `setOpaque(true)` en JLabel para que se vea el color de fondo
7. ❌ No llamar `revalidate()` + `repaint()` tras mover componentes en la GUI
8. ❌ Adquirir locks en orden diferente → deadlock
