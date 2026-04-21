package calculator.domain;

/**
 * Value Object: Divisor distinto de cero.
 * Encapsula la regla: no se puede dividir por cero.
 *s
 */
public final class NonZeroDivisor {

    private final double value;

    public NonZeroDivisor(double value) {
        if (value == 0) {
            throw new IllegalArgumentException("El divisor no puede ser cero.");
        }
        this.value = value;
    }

    public double getValue() {
        return value;
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}
