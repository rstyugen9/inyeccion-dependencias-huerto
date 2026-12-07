# Inyección de Dependencias – Registro de pedidos (Sabor del Huerto)

## Problema y caso de uso
**Sabor del Huerto** es una aplicación de escritorio para administrar la distribución de frutas y verduras. Al registrar un pedido, el sistema debe **descontar el inventario** de cada producto (permitiendo existencia negativa por regla del negocio).

Si el servicio que registra pedidos creara directamente la clase que guarda el inventario (`new RepositorioInventarioArchivo()`), quedaría atado a ese almacenamiento: cambiarlo o probarlo sin tocar archivos requeriría modificar el servicio.

**Caso de uso:** *Registrar pedido y descontar inventario.*
1. El cliente solicita varias líneas (producto y cantidad de cajas).
2. Por cada línea, el servicio busca el producto, calcula la nueva existencia y la guarda.
3. Si la existencia queda negativa, agrega una advertencia al resultado.

## Patrón aplicado: Dependency Injection (inyección por constructor)
| Rol | Clase |
|---|---|
| Abstracción (interfaz) | `RepositorioInventario` |
| Consumidor / servicio | `RegistrarPedidoServicio` |
| Implementación 1 | `RepositorioInventarioMemoria` |
| Implementación 2 | `RepositorioInventarioArchivo` (CSV) |
| Ensamblador (raíz de composición) | `Main` |

El servicio solo declara en su constructor que necesita un `RepositorioInventario`. **No instancia ni localiza** ninguna clase concreta; `Main` decide cuál crear y se la entrega.

### Cómo la inyección reduce el acoplamiento y facilita sustituir dependencias
- **Menor acoplamiento:** `RegistrarPedidoServicio` depende de una interfaz, no de una clase concreta. Sus `import` no incluyen nada de `infraestructura`, así que los cambios de almacenamiento no lo afectan.
- **Sustitución sencilla:** para pasar de memoria a archivo (o a una futura base de datos SQLite) basta con cambiar una línea en `Main`; el servicio no se modifica ni se recompila por ese motivo.
- **Pruebas más fáciles:** se puede inyectar la versión en memoria para probar la lógica sin tocar el disco.
- **Responsabilidades claras:** el servicio contiene la regla del negocio; `Main` se encarga de componer los objetos.

## Estructura de carpetas
```
.
├── README.md
├── .gitignore
├── src/huerto/
│   ├── Main.java                         # raíz de composición
│   ├── dominio/                          # Producto, LineaPedido, ResultadoPedido
│   ├── aplicacion/                       # RepositorioInventario, RegistrarPedidoServicio
│   └── infraestructura/                  # RepositorioInventarioMemoria, RepositorioInventarioArchivo
├── datos/                                # aquí se genera inventario.csv al ejecutar
└── docs/
    ├── flujo_agentico.md
    ├── infografia_patron.png             # infografía del patrón
    └── uml/
        ├── diagrama_clases.svg
        └── diagrama_secuencia.svg
```

## Requisitos
- JDK 17 o superior (probado con JDK 21).
- Git (para clonar el repositorio).

## Instrucciones para ejecutar
Desde la raíz del repositorio:

**Linux / macOS**
```bash
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out huerto.Main
```

**Windows (PowerShell)**
```powershell
mkdir out
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse -Filter *.java src).FullName
java -cp out huerto.Main
```

### Salida esperada
```
=== Repositorio en MEMORIA ===
Pedido registrado para: Fruterías López (2 líneas)
  Advertencia: Inventario negativo en Plátano (-10 cajas); se permite por regla del negocio
  Existencia de Manzana: 30 cajas
  Existencia de Plátano: -10 cajas

=== Repositorio en ARCHIVO CSV (datos/inventario.csv) ===
(mismo resultado, ahora guardado en datos/inventario.csv)
```
El mismo caso de uso produce el mismo resultado con ambas implementaciones, sin modificar `RegistrarPedidoServicio`.
