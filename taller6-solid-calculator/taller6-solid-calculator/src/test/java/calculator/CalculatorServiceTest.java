package calculator;

import calculator.solid.d.CalculatorService;
import calculator.solid.i.BinaryOperation;
import calculator.solid.i.UnaryOperation;
import calculator.solid.o.Addition;
import calculator.solid.o.SquareRoot;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

/**
 * TDD - Tests para CalculatorService.
 * Verifica el principio DIP: el servicio se testea con cualquier implementación de las interfaces.
 * s
 */
@DisplayName("CalculatorService - TDD (DIP)")
class CalculatorServiceTest {

    private CalculatorService service;

    @BeforeEach
    void setUp() {
        service = new CalculatorService(
            Arrays.asList(new Addition()),
            Arrays.asList(new SquareRoot())
        );
    }

    @Test
    @DisplayName("Servicio ejecuta operación binaria correctamente")
    void service_executesBinary() {
        assertEquals(10.0, service.executeBinary(0, 6, 4));
    }

    @Test
    @DisplayName("Servicio ejecuta operación unaria correctamente")
    void service_executesUnary() {
        assertEquals(4.0, service.executeUnary(0, 16), 0.0001);
    }

    @Test
    @DisplayName("Índice inválido en binaria lanza excepción")
    void service_invalidBinaryIndex_throws() {
        assertThrows(IllegalArgumentException.class, () -> service.executeBinary(99, 1, 2));
    }

    @Test
    @DisplayName("Índice inválido en unaria lanza excepción")
    void service_invalidUnaryIndex_throws() {
        assertThrows(IllegalArgumentException.class, () -> service.executeUnary(99, 4));
    }

    @Test
    @DisplayName("DIP: funciona con implementación mock (cualquier BinaryOperation)")
    void service_worksWithAnyBinaryImplementation() {
        // Mock inline: operación que siempre devuelve 42
        BinaryOperation mockOp = new BinaryOperation() {
            @Override public double execute(double a, double b) { return 42.0; }
            @Override public String getName() { return "Mock"; }
        };

        CalculatorService mockService = new CalculatorService(
            Collections.singletonList(mockOp),
            Collections.emptyList()
        );

        assertEquals(42.0, mockService.executeBinary(0, 0, 0));
    }

    @Test
    @DisplayName("División por cero propaga excepción de dominio")
    void service_divisionByZero_propagatesDomainException() {
        // Usamos la operación real de división
        BinaryOperation division = (a, b) -> {
            new calculator.domain.NonZeroDivisor(b);
            return a / b;
        };
        CalculatorService svc = new CalculatorService(
            Collections.singletonList(division),
            Collections.emptyList()
        );
        assertThrows(IllegalArgumentException.class, () -> svc.executeBinary(0, 5, 0));
    }
}
