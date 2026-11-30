package cl.duoc.pedidos360.messaging;

/**
 * Evento de pedido creado. El correo del cliente es opcional: solo viaja cuando la guia nace de una cotizacion.
 */
public record PedidoEvent(Long id, String tracking, String cliente, String destino, double total, String email) {

    /** Constructor sin correo (pedidos creados sin cotizacion de origen). */
    public PedidoEvent(Long id, String tracking, String cliente, String destino, double total) {
        this(id, tracking, cliente, destino, total, null);
    }
}
