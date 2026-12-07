# Flujo agéntico (trabajo asistido)

## Objetivo
Implementar en Java un caso de uso (registrar pedido y descontar inventario) aplicando Dependency Injection, con dos implementaciones intercambiables, y generar la documentación y los diagramas UML requeridos.

## Entradas
- Descripción de la actividad y criterios de aceptación.
- Infografía de referencia de Dependency Injection.
- Contexto del proyecto personal *Sabor del Huerto* (gestión de inventario y pedidos).

## Pasos
1. Elegir el caso de uso del proyecto personal: registrar pedido y descontar inventario.
2. Definir la abstracción `RepositorioInventario` y el servicio `RegistrarPedidoServicio` con inyección por constructor.
3. Crear dos implementaciones: `RepositorioInventarioMemoria` y `RepositorioInventarioArchivo`.
4. Crear `Main` como raíz de composición que ejecuta el mismo caso de uso con ambas.
5. Compilar y ejecutar para verificar la salida.
6. Redactar el README.md y generar los diagramas UML en SVG.
7. Revisión humana, elaboración de la infografía del equipo y subida al repositorio.

## Agentes o herramientas utilizadas
- **Claude (asistente de IA):** generó el borrador del código, README, flujo y diagramas SVG.
- **JDK 21 (javac/java):** compilación y ejecución de la demostración.
- **Git / repositorio remoto:** control de versiones y entrega.
- **Herramienta de diseño del equipo:** elaboración de la infografía.

## Archivos generados
`src/huerto/**` (código Java), `README.md`, `docs/flujo_agentico.md`, `docs/uml/diagrama_clases.svg`, `docs/uml/diagrama_secuencia.svg`, `docs/infografia_patron.png` (equipo).

## Validación humana
- El equipo leyó y entendió cada clase antes de entregarla.
- Se compiló y ejecutó el programa y se comprobó que ambas implementaciones dan el mismo resultado.
- Se verificó que `RegistrarPedidoServicio` no importa ni instancia clases de `infraestructura`.
- Se revisó que los diagramas UML coincidan con el código y que la infografía sea trabajo propio del equipo.
- Se ajustaron nombres y mensajes para que estén en español.
