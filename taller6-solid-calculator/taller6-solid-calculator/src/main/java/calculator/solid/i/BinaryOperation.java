package calculator.solid.i;

/**
 * ISP - Interface Segregation Principle
 * Operación binaria: requiere dos operandos.
 *s
 * No obliga a clases unarias a implementar métodos que no usan.
 */
public interface BinaryOperation {
    double execute(double a, double b);
    String getName();
}
