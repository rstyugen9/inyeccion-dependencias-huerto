package huerto.dominio;

import java.util.List;

/** Resultado de registrar un pedido: cliente y advertencias (p. ej. inventario negativo). */
public record ResultadoPedido(String cliente, int lineasProcesadas, List<String> advertencias) {
}
