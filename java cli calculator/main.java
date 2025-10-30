

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator calc = new Calculator();

        System.out.println("");

        while (true) {
            try {
                System.out.print("\nEnter first number: ");
                String aStr = scanner.nextLine();
                if (aStr.equalsIgnoreCase("exit")) break;
                double a = calc.parseNumber(aStr);

                System.out.print("Enter operator (+ - * / % ^): ");
                String opStr = scanner.nextLine();
                if (opStr.length() != 1) throw new IllegalArgumentException();
                char op = calc.validateOperator(opStr.charAt(0));

                System.out.print("Enter second number: ");
                String bStr = scanner.nextLine();
                double b = calc.parseNumber(bStr);

                double result = calc.calculate(a, b, op);
                System.out.printf("Result: %.4f %c %.4f = %.4f%n", a, op, b, result);

            } catch (NumberFormatException e) {
                System.err.println("Warning: " + e.getMessage());
            } catch (ArithmeticException e) {
                System.err.println("Warning: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.err.println("Warning: " + e.getMessage());
            } catch (Exception e) {
                System.err.println("Warning: Unexpected error: " + e.getMessage());
            }

            System.out.println("\n---");
        }

        System.out.println("Thanks for using  Calculator!");
        scanner.close();
    }
}