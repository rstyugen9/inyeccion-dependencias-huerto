package huerto.infraestructura;

import huerto.aplicacion.RepositorioInventario;
import huerto.dominio.Producto;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Implementación 2: guarda el inventario en un archivo CSV (codigo,nombre,existencia). */
public class RepositorioInventarioArchivo implements RepositorioInventario {

    private final Path ruta;

    public RepositorioInventarioArchivo(Path ruta) {
        this.ruta = ruta;
    }

    @Override
    public Optional<Producto> buscarPorCodigo(String codigo) {
        return Optional.ofNullable(cargar().get(codigo));
    }

    @Override
    public void guardar(Producto producto) {
        Map<String, Producto> productos = cargar();
        productos.put(producto.codigo(), producto);
        escribir(productos);
    }

    private Map<String, Producto> cargar() {
        Map<String, Producto> productos = new LinkedHashMap<>();
        if (!Files.exists(ruta)) {
            return productos;
        }
        try {
            for (String linea : Files.readAllLines(ruta, StandardCharsets.UTF_8)) {
                if (linea.isBlank()) {
                    continue;
                }
                String[] c = linea.split(",");
                productos.put(c[0], new Producto(c[0], c[1], Integer.parseInt(c[2].trim())));
            }
        } catch (IOException e) {
            throw new UncheckedIOException("No se pudo leer el inventario: " + ruta, e);
        }
        return productos;
    }

    private void escribir(Map<String, Producto> productos) {
        List<String> lineas = new ArrayList<>();
        for (Producto p : productos.values()) {
            lineas.add(p.codigo() + "," + p.nombre() + "," + p.existencia());
        }
        try {
            Files.write(ruta, lineas, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new UncheckedIOException("No se pudo escribir el inventario: " + ruta, e);
        }
    }
}
