package calculator;

import calculator.domain.NonZeroDivisor;
import calculator.domain.PositiveNumber;
import calculator.domain.StrictlyPositiveNumber;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * TDD - Tests escritos ANTES de implementar los Value Objects.
 * Cubren: camino feliz + casos borde + errores esperados.
 
 */
@DisplayName("Domain Value Objects - TDD")
class DomainValueObjectsTest {

    // --- PositiveNumber ---

    @Test
    @DisplayName("PositiveNumber acepta cero")
    void positiveNumber_acceptsZero() {
        assertDoesNotThrow(() -> new PositiveNumber(0));
    }

    @Test
    @DisplayName("PositiveNumber acepta valores positivos")
    void positiveNumber_acceptsPositive() {
        PositiveNumber num = new PositiveNumber(9.0);
        assertEquals(9.0, num.getValue());
    }

    @Test
    @DisplayName("PositiveNumber rechaza negativos")
    void positiveNumber_rejectsNegative() {
        IllegalArgumentException ex = assertThrows(
            IllegalArgumentException.class,
            () -> new PositiveNumber(-1.0)
        );
        assertTrue(ex.getMessage().contains("mayor o igual a cero"));
    }

    // --- StrictlyPositiveNumber ---

    @Test
    @DisplayName("StrictlyPositiveNumber acepta valores > 0")
    void strictlyPositive_acceptsPositive() {
        StrictlyPositiveNumber num = new StrictlyPositiveNumber(5.0);
        assertEquals(5.0, num.getValue());
    }

    @Test
    @DisplayName("StrictlyPositiveNumber rechaza cero")
    void strictlyPositive_rejectsZero() {
        assertThrows(IllegalArgumentException.class, () -> new StrictlyPositiveNumber(0));
    }

    @Test
    @DisplayName("StrictlyPositiveNumber rechaza negativos")
    void strictlyPositive_rejectsNegative() {
        assertThrows(IllegalArgumentException.class, () -> new StrictlyPositiveNumber(-3.0));
    }

    // --- NonZeroDivisor ---

    @Test
    @DisplayName("NonZeroDivisor acepta valores distintos de cero")
    void nonZeroDivisor_acceptsNonZero() {
        NonZeroDivisor d = new NonZeroDivisor(2.0);
        assertEquals(2.0, d.getValue());
    }

    @Test
    @DisplayName("NonZeroDivisor rechaza cero")
    void nonZeroDivisor_rejectsZero() {
        IllegalArgumentException ex = assertThrows(
            IllegalArgumentException.class,
            () -> new NonZeroDivisor(0)
        );
        assertTrue(ex.getMessage().contains("cero"));
    }
}
