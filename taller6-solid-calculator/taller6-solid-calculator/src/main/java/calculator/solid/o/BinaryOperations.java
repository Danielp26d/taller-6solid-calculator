package calculator.solid.o;

import calculator.domain.NonZeroDivisor;
import calculator.solid.i.BinaryOperation;

/**
 * OCP - Open/Closed Principle:
 * Cada operación es una clase separada. Para añadir Potencia, Módulo, etc.,
 * se crea una nueva clase SIN modificar las existentes.
 *s
 * LSP - Liskov Substitution Principle:
 * Todas estas clases son sustituibles entre sí donde se espera BinaryOperation.
 */

public class Addition implements BinaryOperation {
    @Override
    public double execute(double a, double b) { return a + b; }
    @Override
    public String getName() { return "Suma"; }
}

class Subtraction implements BinaryOperation {
    @Override
    public double execute(double a, double b) { return a - b; }
    @Override
    public String getName() { return "Resta"; }
}

class Multiplication implements BinaryOperation {
    @Override
    public double execute(double a, double b) { return a * b; }
    @Override
    public String getName() { return "Multiplicación"; }
}

class Division implements BinaryOperation {
    @Override
    public double execute(double a, double b) {
        // Delegamos validación al Value Object del dominio
        NonZeroDivisor divisor = new NonZeroDivisor(b);
        return a / divisor.getValue();
    }
    @Override
    public String getName() { return "División"; }
}

/**
 * Extensión sin modificar clases anteriores (OCP en acción).
 */
class Power implements BinaryOperation {
    @Override
    public double execute(double a, double b) { return Math.pow(a, b); }
    @Override
    public String getName() { return "Potencia"; }
}
