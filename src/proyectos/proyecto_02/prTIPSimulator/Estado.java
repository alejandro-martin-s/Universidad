package proyectos.proyecto_02.prTIPSimulator;

/**
 * Enum que define los estados de los nodos en el protocolo TIP.
 * 
 * Estados según el diagrama:
 * 0. esperoReq: Recibiendo mensajes req de vecinos
 * 1. envioAck: Enviando confirmaciones ack
 * 2. envioReq: Enviando req al único vecino del que no es padre
 * 3. esperoAck: Esperando la confirmación ack
 * 4. contencion: Resolviendo contención (ambos enviaron req simultáneamente)
 * 5. finalizacion: Ha terminado
 */
public enum Estado {
    esperoReq,    // Estado 0: Esperando peticiones req
    envioAck,     // Estado 1: Enviando confirmaciones
    envioReq,     // Estado 2: Enviando petición al posible padre
    esperoAck,    // Estado 3: Esperando confirmación
    contencion,   // Estado 4: Resolviendo contención root
    finalizacion, // Estado 5: Terminado
    soyLider,     // Estado final: Este nodo es el líder
    noSoyLider    // Estado final: Este nodo no es el líder
}
