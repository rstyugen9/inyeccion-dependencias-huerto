package huerto.infraestructura;

import huerto.aplicacion.RepositorioInventario;
import huerto.dominio.Producto;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/** Implementación 1: guarda el inventario solo en memoria (útil para pruebas). */
public class RepositorioInventarioMemoria implements RepositorioInventario {

    private final Map<String, Producto> productos = new HashMap<>();

    @Override
    public Optional<Producto> buscarPorCodigo(String codigo) {
        return Optional.ofNullable(productos.get(codigo));
    }

    @Override
    public void guardar(Producto producto) {
        productos.put(producto.codigo(), producto);
    }
}
