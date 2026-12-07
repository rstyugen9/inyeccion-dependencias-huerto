package huerto;

import huerto.aplicacion.RegistrarPedidoServicio;
import huerto.aplicacion.RepositorioInventario;
import huerto.dominio.LineaPedido;
import huerto.dominio.Producto;
import huerto.dominio.ResultadoPedido;
import huerto.infraestructura.RepositorioInventarioArchivo;
import huerto.infraestructura.RepositorioInventarioMemoria;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * RAÍZ DE COMPOSICIÓN: aquí (y solo aquí) se eligen las clases concretas
 * y se inyectan en el servicio. El consumidor no sabe cuál recibe.
 */
public class Main {

    public static void main(String[] args) throws IOException {
        // Composición 1: inventario en memoria
        RepositorioInventario enMemoria = new RepositorioInventarioMemoria();
        ejecutarCasoDeUso("Repositorio en MEMORIA", enMemoria);

        // Composición 2: inventario en archivo CSV
        Path ruta = Path.of("datos", "inventario.csv");
        Files.createDirectories(ruta.getParent());
        Files.deleteIfExists(ruta);
        RepositorioInventario enArchivo = new RepositorioInventarioArchivo(ruta);
        ejecutarCasoDeUso("Repositorio en ARCHIVO CSV (" + ruta + ")", enArchivo);
    }

    private static void ejecutarCasoDeUso(String titulo, RepositorioInventario repositorio) {
        System.out.println("=== " + titulo + " ===");

        // Datos iniciales
        repositorio.guardar(new Producto("MAN-01", "Manzana", 50));
        repositorio.guardar(new Producto("PLA-01", "Plátano", 30));

        // Se inyecta la dependencia por constructor
        RegistrarPedidoServicio servicio = new RegistrarPedidoServicio(repositorio);

        ResultadoPedido resultado = servicio.registrarPedido("Fruterías López", List.of(
                new LineaPedido("MAN-01", 20),
                new LineaPedido("PLA-01", 40)));

        System.out.println("Pedido registrado para: " + resultado.cliente()
                + " (" + resultado.lineasProcesadas() + " líneas)");
        resultado.advertencias().forEach(a -> System.out.println("  Advertencia: " + a));

        for (String codigo : List.of("MAN-01", "PLA-01")) {
            repositorio.buscarPorCodigo(codigo).ifPresent(p ->
                    System.out.println("  Existencia de " + p.nombre() + ": " + p.existencia() + " cajas"));
        }
        System.out.println();
    }
}
