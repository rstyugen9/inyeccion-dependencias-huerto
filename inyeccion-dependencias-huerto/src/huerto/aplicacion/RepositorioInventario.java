package huerto.aplicacion;

import huerto.dominio.Producto;

import java.util.Optional;

/**
 * ABSTRACCIÓN de la que depende el caso de uso.
 * El servicio solo conoce este contrato, nunca una clase concreta.
 */
public interface RepositorioInventario {

    Optional<Producto> buscarPorCodigo(String codigo);

    void guardar(Producto producto);
}
