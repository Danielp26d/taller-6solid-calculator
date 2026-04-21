package calculator;

import calculator.solid.o.Addition;
import calculator.solid.o.SquareRoot;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * TDD - Tests para operaciones concretas.
 * Escritos antes de implementar, guían el diseño.
 * s
 */
@DisplayName("Operations - TDD")
class OperationsTest {

    // --- Addition ---

    @Test
    @DisplayName("Suma: 3 + 4 = 7")
    void addition_positiveNumbers() {
        assertEquals(7.0, new Addition().execute(3, 4));
    }

    @Test
    @DisplayName("Suma: números negativos")
    void addition_negativeNumbers() {
        assertEquals(-1.0, new Addition().execute(-3, 2));
    }

    @Test
    @DisplayName("Suma: cero")
    void addition_withZero() {
        assertEquals(5.0, new Addition().execute(5, 0));
    }

    // --- SquareRoot ---

    @Test
    @DisplayName("Raíz cuadrada de 9 = 3")
    void squareRoot_perfectSquare() {
        assertEquals(3.0, new SquareRoot().execute(9), 0.0001);
    }

    @Test
    @DisplayName("Raíz cuadrada de 0 = 0")
    void squareRoot_zero() {
        assertEquals(0.0, new SquareRoot().execute(0), 0.0001);
    }

    @Test
    @DisplayName("Raíz cuadrada de negativo lanza excepción de dominio")
    void squareRoot_negative_throwsDomainException() {
        IllegalArgumentException ex = assertThrows(
            IllegalArgumentException.class,
            () -> new SquareRoot().execute(-4)
        );
        assertTrue(ex.getMessage().contains("mayor o igual a cero"));
    }
}
