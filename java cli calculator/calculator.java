package com.systech;

public class Calculator {

    public double calculate(double a, double b, char op) {
        return switch (op) {
            case '+' -> a + b;
            case '-' -> a - b;
            case '*' -> a * b;
            case '/' -> {
                if (b == 0) throw new ArithmeticException("Division by zero");
                yield a / b;
            }
            case '%' -> {
                if (b == 0) throw new ArithmeticException("Modulo by zero");
                yield a % b;
            }
            case '^' -> Math.pow(a, b);
            default -> throw new IllegalArgumentException("Unknown operator: " + op);
        };
    }

    public double parseNumber(String input) {
        try {
            return Double.parseDouble(input.trim());
        } catch (NumberFormatException e) {
            throw new NumberFormatException("Invalid number: \"" + input + "\"");
        }
    }

    public char validateOperator(char op) {
        String valid = "+-*/%^";
        if (valid.indexOf(op) == -1) {
            throw new IllegalArgumentException("Unsupported operator: " + op);
        }
        return op;
    }
}