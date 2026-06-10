package java_basics;

import java.util.Scanner;

abstract class Calculator {

    abstract double add(double a, double b);

    abstract double subtract(double a, double b);

    abstract double multiply(double a, double b);

    abstract double divide(double a, double b);
}

class SimpleCalculator extends Calculator {

    private double result;

    SimpleCalculator() {
        System.out.println("Calculator Started...");
    }

    @Override
    double add(double a, double b) {
        result = a + b;
        return result;
    }

    @Override
    double subtract(double a, double b) {
        result = a - b;
        return result;
    }

    @Override
    double multiply(double a, double b) {
        result = a * b;
        return result;
    }

    @Override
    double divide(double a, double b) {

        if (b == 0) {
            throw new ArithmeticException("Divisor Must Not Be Zero");
        }

        result = a / b;
        return result;
    }

    public double getResult() {
        return result;
    }
}

public class simple_calc {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        SimpleCalculator calc = new SimpleCalculator();

        System.out.println("=== OOPS Calculator ===");
        
        System.out.println("Basic Operations Only(+ , - , * , /)");
        
        System.out.println("Enter 'Exit' to Close");
        
        while (true) {

            try {

                System.out.print("\nEnter first number: ");
                String input = scanner.nextLine();

                if (input.equalsIgnoreCase("exit")) {
                    System.out.println("Goodbye!");
                    break;
                }

                double firstNumber = Double.parseDouble(input);

                System.out.print("Enter operator (+, -, *, /): ");
                char operator = scanner.nextLine().charAt(0);

                System.out.print("Enter second number: ");
                double secondNumber = Double.parseDouble(scanner.nextLine());

                double result = 0;

                switch (operator) {

                    case '+':
                        result = calc.add(firstNumber, secondNumber);
                        break;

                    case '-':
                        result = calc.subtract(firstNumber, secondNumber);
                        break;

                    case '*':
                        result = calc.multiply(firstNumber, secondNumber);
                        break;

                    case '/':
                        result = calc.divide(firstNumber, secondNumber);
                        break;

                    default:
                        throw new IllegalArgumentException("Invalid Operator");
                }

                
                if (result == (long) result) {
                    System.out.println("Result: " + (long) result);
                } else {
                    System.out.println("Result: " + result);
                }

            } catch (NumberFormatException e) {

                System.out.println("Please Enter Valid Numbers");

            } catch (ArithmeticException e) {

                System.out.println(e.getMessage());

            } catch (IllegalArgumentException e) {

                System.out.println(e.getMessage());

            } catch (StringIndexOutOfBoundsException e) {

                System.out.println("Please Enter Operator");
            }
        }

        scanner.close();
    }
}