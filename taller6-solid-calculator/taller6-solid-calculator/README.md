# Taller 6 – Calculadora SOLID

#Daniel Prieto

## Estructura del Proyecto


src/
├── main/java/calculator/
│   ├── initial/
│   │   └── CalculadoraSolid.java        ← Fase 1: código espagueti monolítico
│   ├── domain/
│   │   ├── PositiveNumber.java          ← DDD: número ≥ 0
│   │   ├── StrictlyPositiveNumber.java  ← DDD: número > 0
│   │   └── NonZeroDivisor.java         ← DDD: divisor ≠ 0
│   └── solid/
│       ├── i/  (ISP)
│       │   ├── BinaryOperation.java
│       │   └── UnaryOperation.java
│       ├── o/  (OCP + LSP)
│       │   ├── BinaryOperations.java    ← Addition, Subtraction, Division, Power
│       │   └── UnaryOperations.java    ← SquareRoot, NaturalLog
│       ├── s/  (SRP)
│       │   └── ConsoleUI.java
│       └── d/  (DIP)
│           └── CalculatorService.java
└── test/java/calculator/
    ├── DomainValueObjectsTest.java
    ├── OperationsTest.java
    └── CalculatorServiceTest.java
```

---

## Fase 2 – Reflexión Crítica sobre el Código Inicial

### 01. ¿Qué responsabilidades tiene exactamente esta clase?

`CalculadoraSolid` hace todo al mismo tiempo: muestra el menú en consola, lee la entrada del usuario, ejecuta la lógica aritmética y valida las reglas de negocio (no dividir por cero, no raíz negativa). Son al menos cuatro responsabilidades distintas en una sola clase.

### 02. Si cambio la forma de imprimir en consola, ¿qué pasa con las operaciones?

Hay que modificar la misma clase donde viven las operaciones. Cualquier cambio en la UI (por ejemplo, cambiar `System.out.println` por un logger o una respuesta HTTP) toca el mismo archivo que contiene la lógica aritmética, aumentando el riesgo de romper algo.

### 03. Si quiero tener 2 menús distintos, ¿qué debería modificar?

Habría que duplicar la clase completa o añadir condicionales dentro del `do-while`, mezclando aún más responsabilidades. No existe separación entre la presentación y el comportamiento.

### 04. ¿Cómo adiciono operaciones nuevas (ej. Potencia)? ¿Rompe algo más?

Se tendría que agregar un nuevo `else if` al bloque principal. Eso modifica la clase existente cada vez que crece la funcionalidad, violando el principio Abierto/Cerrado. Un error tipográfico en el nuevo `else if` puede romper las operaciones ya existentes.

### 05. ¿Qué pasa si ingreso validaciones de dominio? ¿Dónde irían?

En el código actual, las validaciones (`if (b == 0)`, `if (a < 0)`) están embebidas dentro del bucle principal del menú. No hay forma de reutilizarlas ni de probarlas de forma aislada. Si la misma validación aplica en otro contexto (por ejemplo, vía API), habría que copiarla y pegarla.

---

## Fase 3 – Principios SOLID Aplicados

### S – Single Responsibility
- `ConsoleUI`: solo maneja entrada/salida de consola.
- `CalculatorService`: solo orquesta la ejecución de operaciones.
- `Addition`, `SquareRoot`, etc.: cada clase implementa una sola operación.

### O – Open/Closed
- Para agregar `Power` o `Modulo`, se crea una nueva clase que implementa `BinaryOperation`. Las clases existentes no se tocan.

### L – Liskov Substitution
- Cualquier clase que implemente `BinaryOperation` puede reemplazar a otra sin que `CalculatorService` o `ConsoleUI` lo noten. Los tests con mocks lo demuestran.

### I – Interface Segregation
- `BinaryOperation` y `UnaryOperation` están separadas. Una operación unaria como `SquareRoot` no está obligada a implementar un método `execute(double a, double b)` que nunca usaría.

### D – Dependency Inversion
- `CalculatorService` depende de las interfaces `BinaryOperation` y `UnaryOperation`, no de `Addition` o `SquareRoot` directamente.
- Las implementaciones concretas se inyectan desde el punto de composición (`ConsoleUI.main`).

---

## TDD – Evidencia

Los tests fueron escritos en el siguiente orden (guiando la implementación):

1. `DomainValueObjectsTest` → guió la creación de `PositiveNumber`, `StrictlyPositiveNumber`, `NonZeroDivisor`.
2. `OperationsTest` → guió la implementación de `Addition` y `SquareRoot`.
3. `CalculatorServiceTest` → guió la creación de `CalculatorService` y verificó el DIP con mocks.

Casos cubiertos: camino feliz, cero, negativos, índice inválido, división por cero, logaritmo de valor no positivo, sustitución por mock.

---

## DDD – Domain-Driven Design

Las reglas de negocio aritmético viven exclusivamente en la capa `domain/`:

| Value Object            | Regla encapsulada                        |
|-------------------------|------------------------------------------|
| `PositiveNumber`        | Valor ≥ 0 (para raíz cuadrada)           |
| `StrictlyPositiveNumber`| Valor > 0 (para logaritmo natural)       |
| `NonZeroDivisor`        | Valor ≠ 0 (para división)                |

Ninguna validación de negocio aparece en `ConsoleUI` ni en `CalculatorService`. Si se cambia la regla (por ejemplo, admitir raíces complejas), solo se modifica el Value Object correspondiente.
