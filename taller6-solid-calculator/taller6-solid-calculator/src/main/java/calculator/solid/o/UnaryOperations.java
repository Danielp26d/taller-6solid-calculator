package calculator.solid.o;

import calculator.domain.PositiveNumber;
import calculator.domain.StrictlyPositiveNumber;
import calculator.solid.i.UnaryOperation;

/**
 * OCP: Nuevas operaciones unarias se agregan como nuevas clases.
 * LSP: Cada clase es sustituible donde se espera UnaryOperation.
 *s
 */

public class SquareRoot implements UnaryOperation {
    @Override
    public double execute(double a) {
        PositiveNumber num = new PositiveNumber(a); // Regla de dominio aplicada aquí
        return Math.sqrt(num.getValue());
    }
    @Override
    public String getName() { return "Raíz Cuadrada"; }
}

class NaturalLog implements UnaryOperation {
    @Override
    public double execute(double a) {
        StrictlyPositiveNumber num = new StrictlyPositiveNumber(a); // Regla de dominio
        return Math.log(num.getValue());
    }
    @Override
    public String getName() { return "Logaritmo Natural"; }
}
