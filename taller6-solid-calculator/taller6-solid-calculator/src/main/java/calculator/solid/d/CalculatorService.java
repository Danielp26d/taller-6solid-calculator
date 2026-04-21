package calculator.solid.d;

import calculator.solid.i.BinaryOperation;
import calculator.solid.i.UnaryOperation;

import java.util.List;

/**
 * SRP - Responsabilidad única: ejecutar cálculos.
 * DIP - Depende de abstracciones (interfaces), no de implementaciones concretas.
 * s
 * Este servicio no sabe nada de consola, ni de qué operaciones específicas existen.
 * Recibe las operaciones inyectadas desde afuera (Dependency Injection).
 */
public class CalculatorService {

    private final List<BinaryOperation> binaryOperations;
    private final List<UnaryOperation> unaryOperations;

    // DIP: las dependencias se inyectan, no se instancian aquí
    public CalculatorService(List<BinaryOperation> binaryOperations,
                             List<UnaryOperation> unaryOperations) {
        this.binaryOperations = binaryOperations;
        this.unaryOperations = unaryOperations;
    }

    public double executeBinary(int index, double a, double b) {
        if (index < 0 || index >= binaryOperations.size()) {
            throw new IllegalArgumentException("Operación binaria no válida: " + index);
        }
        return binaryOperations.get(index).execute(a, b);
    }

    public double executeUnary(int index, double a) {
        if (index < 0 || index >= unaryOperations.size()) {
            throw new IllegalArgumentException("Operación unaria no válida: " + index);
        }
        return unaryOperations.get(index).execute(a);
    }

    public List<BinaryOperation> getBinaryOperations() {
        return binaryOperations;
    }

    public List<UnaryOperation> getUnaryOperations() {
        return unaryOperations;
    }
}
