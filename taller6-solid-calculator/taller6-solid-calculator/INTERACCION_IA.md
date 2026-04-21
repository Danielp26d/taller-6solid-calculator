# Documento de Interacción con IA – Taller 6 SOLID

# Daniel Prieto 

## Resumen del Pair Programming con IA

Este documento registra los prompts utilizados, los errores que la IA corrigió y cómo se guió el proceso de refactorización iterativa.

---

## Fase 1 – Código Inicial (El Monstruo)

**Prompt usado:**
> "Calculadora SoLiD. Quiero crear un programa en java que tenga operaciones aritmeticas entre numeros enteros, de tipo binarias (suma, resta, etc) y unarias (raiz cuadrada, logaritmo natural). Es una aplicación de consola. Tip: quiero todo en la misma clase"

**Resultado:** La IA generó `CalculadoraSolid.java` con un único `main()` que mezcla menú, lógica aritmética y validaciones en un bloque `do-while` con múltiples `else if`.

**Problema detectado:** La clase viola SRP (múltiples responsabilidades), OCP (hay que modificarla para agregar operaciones), y hace imposible el testing unitario aislado.

---

## Fase 2 – Reflexión guiada

**Prompt usado:**
> "Analiza el código anterior. ¿Cuántas responsabilidades tiene esta clase? ¿Qué principios SOLID viola y por qué?"

**Respuesta de la IA:** Identificó 4 responsabilidades: UI, lógica aritmética, validación de dominio y control de flujo. Señaló violaciones de SRP, OCP e ISP.

**Corrección aplicada:** La IA inicialmente sugirió solo separar en dos clases (UI + lógica). Se le guió para ir más lejos con el siguiente prompt:

> "No es suficiente. Piensa en DDD: ¿dónde deberían vivir las reglas de negocio como 'no dividir por cero'? ¿Puede un Value Object encapsular esa restricción?"

---

## Fase 3 – Refactorización Iterativa

### Iteración 1 – Dominio (DDD)

**Prompt:**
> "Crea Value Objects en un paquete `domain` para encapsular estas reglas: (1) número mayor o igual a cero para raíz cuadrada, (2) número estrictamente positivo para logaritmo, (3) divisor distinto de cero. Usa TDD: escribe el test primero."

**Error de la IA:** Inicialmente puso las validaciones con `assert` en lugar de lanzar `IllegalArgumentException`. Se corrigió con:

> "Los `assert` no se ejecutan por defecto en JVM de producción. Usa `IllegalArgumentException` con un mensaje descriptivo."

**Resultado:** `PositiveNumber`, `StrictlyPositiveNumber`, `NonZeroDivisor` + sus tests.

---

### Iteración 2 – ISP (Interfaces Segregadas)

**Prompt:**
> "Aplica Interface Segregation: crea dos interfaces separadas, una para operaciones binarias y otra para unarias. Justifica por qué no deben estar en la misma interfaz."

**Error de la IA:** Propuso una sola interfaz `Operation` con dos métodos: `execute(double a, double b)` y `execute(double a)`, lo que obliga a todas las clases a implementar ambos.

**Corrección:**
> "Eso viola ISP. Una operación unaria como SquareRoot no debería tener que implementar `execute(double a, double b)`. Separa en `BinaryOperation` y `UnaryOperation`."

---

### Iteración 3 – OCP + LSP (Operaciones Concretas)

**Prompt:**
> "Implementa cada operación (Suma, Resta, Multiplicación, División, Potencia, Raíz, Logaritmo) como una clase separada que implemente la interfaz correspondiente. Aplica OCP: agregar una nueva operación no debe modificar las existentes. Aplica LSP: cada clase debe ser sustituible."

**Observación de la IA:** Preguntó si `Division` debía validar internamente o lanzar una excepción genérica.

**Guía dada:**
> "Delega la validación al Value Object `NonZeroDivisor` del dominio. La operación no inventa reglas, las aplica."

---

### Iteración 4 – SRP (UI separada)

**Prompt:**
> "Crea una clase `ConsoleUI` con responsabilidad única: manejar la entrada y salida de consola. No debe contener ninguna lógica aritmética. Si mañana quisiera crear una interfaz web, ¿qué debería reemplazar?"

**Respuesta de la IA:** Correctamente identificó que solo `ConsoleUI` necesitaría reemplazarse.

---

### Iteración 5 – DIP (Inyección de Dependencias)

**Prompt:**
> "Crea `CalculatorService` que dependa de las interfaces `BinaryOperation` y `UnaryOperation`, no de las implementaciones concretas. Las dependencias deben inyectarse por constructor. Escribe el test con un mock inline para demostrar el principio."

**Error de la IA:** Usó `new Addition()` dentro de `CalculatorService`, acoplándolo a la implementación.

**Corrección:**
> "Eso rompe DIP. El servicio no debe instanciar sus dependencias. Recíbelas por constructor. El ensamblado ocurre en el `main`."

---

### Iteración 6 – TDD Completo

**Prompt:**
> "Genera tests unitarios completos para: (1) los Value Objects del dominio cubriendo camino feliz, cero y negativos, (2) las operaciones concretas, (3) `CalculatorService` con mock inline para demostrar DIP. Usa JUnit 5 con `@DisplayName`."

**Ajuste requerido:** La IA no incluyó el caso de división por cero propagado a través del servicio. Se solicitó:

> "Agrega un test que verifique que cuando la operación de división lanza `IllegalArgumentException` por divisor cero, el servicio la propaga correctamente sin atraparla."

---

## Lecciones del Pair Programming

- La IA genera código funcional rápido, pero tiende a mezclar capas si no se la guía explícitamente hacia DDD.
- Cada principio SOLID requiere un prompt enfocado; un único prompt "aplica SOLID" produce resultados superficiales.
- Las correcciones más valiosas ocurrieron cuando la IA propuso atajos (como `assert` o mezclar validación en la UI) y se le redirigió hacia el diseño correcto.
- El orden TDD → Dominio → Interfaces → Implementaciones → Servicio → UI reflejó el flujo Outside-In de desarrollo guiado por pruebas.
