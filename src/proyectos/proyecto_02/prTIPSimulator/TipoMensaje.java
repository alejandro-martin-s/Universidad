package proyectos.proyecto_02.prTIPSimulator;

/**
 * Enum que define los tipos de mensajes intercambiados entre nodos en el protocolo TIP.
 * 
 * - req: Petición para establecer relación padre-hijo
 * - ack: Confirmación de la petición
 * - cara: Resultado del lanzamiento de moneda (usado en contención)
 * - cruz: Resultado del lanzamiento de moneda (usado en contención)
 * - lider: Notificación de que el nodo es el líder
 * - noLider: Notificación de que el nodo no es el líder
 */
public enum TipoMensaje {
    req,      // Petición de ser hijo
    ack,      // Confirmación
    cara,     // Resultado moneda: cara
    cruz,     // Resultado moneda: cruz
    lider,    // Es el líder
    noLider   // No es el líder
}
