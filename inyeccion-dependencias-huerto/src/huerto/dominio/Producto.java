package huerto.dominio;

/**
 * Producto del inventario de Sabor del Huerto.
 * La existencia se mide en cajas y PUEDE ser negativa (regla del negocio:
 * se permite vender aunque el sistema aún no tenga registrada la entrada).
 */
public record Producto(String codigo, String nombre, int existencia) {

    public Producto conExistencia(int nuevaExistencia) {
        return new Producto(codigo, nombre, nuevaExistencia);
    }
}
