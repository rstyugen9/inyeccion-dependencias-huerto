package huerto.aplicacion;

import huerto.dominio.LineaPedido;
import huerto.dominio.Producto;
import huerto.dominio.ResultadoPedido;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * CONSUMIDOR de la dependencia. Caso de uso: registrar un pedido y descontar inventario.
 * No usa "new" con clases concretas ni busca su dependencia: la recibe por constructor.
 */
public class RegistrarPedidoServicio {

    private final RepositorioInventario repositorio;

    // Inyección por constructor
    public RegistrarPedidoServicio(RepositorioInventario repositorio) {
        this.repositorio = Objects.requireNonNull(repositorio, "El repositorio es obligatorio");
    }

    public ResultadoPedido registrarPedido(String cliente, List<LineaPedido> lineas) {
        List<String> advertencias = new ArrayList<>();

        for (LineaPedido linea : lineas) {
            Producto producto = repositorio.buscarPorCodigo(linea.codigoProducto())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Producto no encontrado: " + linea.codigoProducto()));

            int nuevaExistencia = producto.existencia() - linea.cantidad();
            if (nuevaExistencia < 0) {
                advertencias.add("Inventario negativo en " + producto.nombre()
                        + " (" + nuevaExistencia + " cajas); se permite por regla del negocio");
            }
            repositorio.guardar(producto.conExistencia(nuevaExistencia));
        }
        return new ResultadoPedido(cliente, lineas.size(), advertencias);
    }
}
