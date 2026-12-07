package huerto.dominio;

/** Una línea de un pedido: qué producto y cuántas cajas pide el cliente. */
public record LineaPedido(String codigoProducto, int cantidad) {

    public LineaPedido {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero: " + codigoProducto);
        }
    }
}
