package calculator.domain;

/**
 * Value Object: Número positivo estricto (para raíz cuadrada, logaritmo).
 * Encapsula la regla de negocio: el valor debe ser positivo.
 * DDD: las invariantes viven aquí, no en la UI ni en los servicios.
 *s
 */
public final class PositiveNumber {

    private final double value;

    public PositiveNumber(double value) {
        if (value < 0) {
            throw new IllegalArgumentException(
                "El número debe ser mayor o igual a cero. Recibido: " + value
            );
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
