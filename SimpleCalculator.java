
import java.util.Scanner;

public class SimpleCalculator {

    public static void main(String[] args) {
        // read first number
        try (Scanner scanner = new Scanner(System.in)) {
            // read first number
            System.out.print("Enter first number for operation: ");
            double num1 = scanner.nextDouble();

            // read for operator
            System.out.print("Enter operator to be used for operation (+, -, *, /, %) : ");
            char operator = scanner.next().charAt(0);

            // read second number
            System.out.print("Enter second number for operation: ");
            double num2 = scanner.nextDouble();

            // set the initial result state to zero
            double result = 0;
            boolean validOperation = true;

            // creating a switch case to perfrom operation based on the selector inputed
            switch (operator) {
                case '+' ->
                    result = num1 + num2;

                case '-' ->
                    result = num1 - num2;

                case '*' ->
                    result = num1 * num2;

                case '/' -> {
                    if (num2 != 0) {
                        result = num1 / num2;
                    } else {
                        System.err.println("Error: Division by zero is not allowed");
                        validOperation = false;
                    }
                }

                case '%' -> {
                    if (num2 != 0) {
                        result = num1 % num2;
                    } else {
                        System.err.println("Error: Modulo by zero is not allowed");
                        validOperation = false;
                    }
                }
                default -> {
                    System.err.println("Error: Inavlid operation. Please use +, -, *, /, or %");
                    validOperation = false;
                }
            }

            if (validOperation) {
                System.out.println("Result: " + " " + num1 + " " + operator + " " + num2 + " " + "=" + " " + result);
            }
        }
    }
}
