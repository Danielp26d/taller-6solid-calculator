package calculator.initial;

import java.util.Scanner;

/**
 * FASE 1 - Código Espagueti Monolítico
 * Generado intencionalmente con TODO en una sola clase.
 * Viola múltiples principios SOLID.
 *s
 */
public class CalculadoraSolid {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("===== CALCULADORA SOLID =====");
            System.out.println("--- Operaciones Binarias ---");
            System.out.println("1. Suma");
            System.out.println("2. Resta");
            System.out.println("3. Multiplicación");
            System.out.println("4. División");
            System.out.println("--- Operaciones Unarias ---");
            System.out.println("5. Raíz Cuadrada");
            System.out.println("6. Logaritmo Natural");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();

            if (opcion == 1) {
                System.out.print("Ingrese el primer número: ");
                double a = scanner.nextDouble();
                System.out.print("Ingrese el segundo número: ");
                double b = scanner.nextDouble();
                double resultado = a + b;
                System.out.println("Resultado: " + resultado);
            } else if (opcion == 2) {
                System.out.print("Ingrese el primer número: ");
                double a = scanner.nextDouble();
                System.out.print("Ingrese el segundo número: ");
                double b = scanner.nextDouble();
                double resultado = a - b;
                System.out.println("Resultado: " + resultado);
            } else if (opcion == 3) {
                System.out.print("Ingrese el primer número: ");
                double a = scanner.nextDouble();
                System.out.print("Ingrese el segundo número: ");
                double b = scanner.nextDouble();
                double resultado = a * b;
                System.out.println("Resultado: " + resultado);
            } else if (opcion == 4) {
                System.out.print("Ingrese el primer número: ");
                double a = scanner.nextDouble();
                System.out.print("Ingrese el segundo número: ");
                double b = scanner.nextDouble();
                if (b == 0) {
                    System.out.println("Error: No se puede dividir por cero.");
                } else {
                    double resultado = a / b;
                    System.out.println("Resultado: " + resultado);
                }
            } else if (opcion == 5) {
                System.out.print("Ingrese el número: ");
                double a = scanner.nextDouble();
                if (a < 0) {
                    System.out.println("Error: No se puede calcular la raíz de un número negativo.");
                } else {
                    double resultado = Math.sqrt(a);
                    System.out.println("Resultado: " + resultado);
                }
            } else if (opcion == 6) {
                System.out.print("Ingrese el número: ");
                double a = scanner.nextDouble();
                if (a <= 0) {
                    System.out.println("Error: El logaritmo solo está definido para números positivos.");
                } else {
                    double resultado = Math.log(a);
                    System.out.println("Resultado: " + resultado);
                }
            } else if (opcion != 0) {
                System.out.println("Opción no válida.");
            }

        } while (opcion != 0);

        System.out.println("Hasta luego.");
        scanner.close();
    }
}
