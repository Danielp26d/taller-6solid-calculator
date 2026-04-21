package calculator.solid.s;

import calculator.solid.d.CalculatorService;
import calculator.solid.i.BinaryOperation;
import calculator.solid.i.UnaryOperation;
import calculator.solid.o.Addition;
import calculator.solid.o.SquareRoot;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

/**
 * SRP - Responsabilidad única: manejar la interfaz de consola.
 * No contiene lógica de negocio ni operaciones aritméticas.
 *s
 * DIP en acción: instancia el servicio con sus dependencias inyectadas.
 * Si mañana se necesita una UI web, solo se reemplaza esta clase.
 */
public class ConsoleUI {

    private final CalculatorService service;
    private final Scanner scanner;

    public ConsoleUI(CalculatorService service) {
        this.service = service;
        this.scanner = new Scanner(System.in);
    }

    public void run() {
        int opcion;
        int totalBinary = service.getBinaryOperations().size();
        int totalUnary = service.getUnaryOperations().size();

        do {
            System.out.println("\n===== CALCULADORA SOLID REFACTORIZADA =====");
            System.out.println("--- Operaciones Binarias ---");
            for (int i = 0; i < totalBinary; i++) {
                System.out.println((i + 1) + ". " + service.getBinaryOperations().get(i).getName());
            }
            System.out.println("--- Operaciones Unarias ---");
            for (int i = 0; i < totalUnary; i++) {
                System.out.println((totalBinary + i + 1) + ". " + service.getUnaryOperations().get(i).getName());
            }
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();

            if (opcion > 0 && opcion <= totalBinary) {
                System.out.print("Ingrese el primer número: ");
                double a = scanner.nextDouble();
                System.out.print("Ingrese el segundo número: ");
                double b = scanner.nextDouble();
                try {
                    double resultado = service.executeBinary(opcion - 1, a, b);
                    System.out.println("Resultado: " + resultado);
                } catch (IllegalArgumentException e) {
                    System.out.println("Error de dominio: " + e.getMessage());
                }
            } else if (opcion > totalBinary && opcion <= totalBinary + totalUnary) {
                System.out.print("Ingrese el número: ");
                double a = scanner.nextDouble();
                try {
                    double resultado = service.executeUnary(opcion - totalBinary - 1, a);
                    System.out.println("Resultado: " + resultado);
                } catch (IllegalArgumentException e) {
                    System.out.println("Error de dominio: " + e.getMessage());
                }
            } else if (opcion != 0) {
                System.out.println("Opción no válida.");
            }

        } while (opcion != 0);

        System.out.println("Hasta luego.");
        scanner.close();
    }

    public static void main(String[] args) {
        // Composición raíz: aquí se ensambla todo (DIP)
        List<BinaryOperation> binarias = Arrays.asList(
            new Addition(),
            new calculator.solid.o.Addition() // sustituir con todas las operaciones reales
            // En un proyecto real: new Subtraction(), new Multiplication(), new Division(), new Power()
        );

        List<UnaryOperation> unarias = Arrays.asList(
            new SquareRoot()
            // new NaturalLog()
        );

        CalculatorService service = new CalculatorService(binarias, unarias);
        new ConsoleUI(service).run();
    }
}
