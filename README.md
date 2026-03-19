# Laboratorio Patrones de Comportamiento: Chain of Responsibility y Command

Este proyecto es una implementación en **Spring Boot** de los patrones de diseño orientados a comportamiento: **Chain of Responsibility (CoR)** y **Command**.

## Descripción Técnica

### 1. Chain of Responsibility (CoR)
Se utiliza para validar pedidos a través de una cadena secuencial de reglas, separando la lógica de validación de la lógica de procesamiento.
- **`ValidadorPedido`**: Clase abstracta base que permite encadenar (fluent API) mediante `setNext()`.
- **`ValidadorStock`**: Verifica que el pedido no exceda las 10 unidades.
- **`ValidadorMonto`**: Verifica que el total del pedido sea mayor o igual a $5000.0.
- **`ValidadorCredito`**: Valida que el crédito del usuario asociado esté aprobado (`creditoOk = true`).

### 2. Command
Permite encapsular acciones de operaciones sobre el pedido y almacenar un historial para soportar operaciones de rehacer/deshacer (`undo`).
- **`Comando`**: Interfaz con métodos `execute()` y `undo()`.
- **`ComandoConfirmar`**: Cambia el estado del pedido a `CONFIRMADO` (Guarda el estado previo para `undo()`).
- **`ComandoAplicarDescuento`**: Aplica un porcentaje de descuento al total (Guarda el valor previo para `undo()`).
- **`HistorialComandos`**: Componente de Spring (`@Component`) que actúa como un recoker/invoker. Almacena los comandos ejecutados en un `Deque<Comando>` y permite invocar el método `deshacer()`.

## Instrucciones de Ejecución

El proyecto está configurado con **Maven** y Java 17.

### 1. Ejecutar las pruebas
La suite de pruebas con JUnit 5 cubre 5 escenarios (pedido válido, rechazos por distintas validaciones, confirmación con deshacer y descuento con deshacer):
```bash
mvn clean test
```

### 2. Ejecutar la Aplicación Spring Boot
Para ejecutar la simulación principal en la consola a través de `CommandLineRunner`:
```bash
mvn spring-boot:run
```

**Nota**: En la carpeta `evidencias/` puedes encontrar el resultado de la ejecución de las pruebas y la captura de pantalla de la terminal validando su correcto funcionamiento.
