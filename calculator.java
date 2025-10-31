// 🧮 Simple Calculator in Java
// Author: Darin
// Description: A console-based calculator that performs basic arithmetic operations.

import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double num1, num2;
        char operator;

        System.out.println("=== Simple Java Calculator ===");
        System.out.print("Enter first number: ");
        num1 = input.nextDouble();

        System.out.print("Enter an operator (+, -, *, /): ");
        operator = input.next().charAt(0);

        System.out.print("Enter second number: ");
        num2 = input.nextDouble();

        double result;

        switch (operator) {
            case '+':
                result = num1 + num2;
                break;
            case '-':
                result = num1 - num2;
                break;
            case '*':
                result = num1 * num2;
                break;
            case '/':
                if (num2 != 0)
                    result = num1 / num2;
                else {
                    System.out.println("Error: Division by zero is not allowed.");
                    input.close();
                    return;
                }
                break;
            default:
                System.out.println("Invalid operator! Please use +, -, *, or /.");
                input.close();
                return;
        }

        System.out.printf("Result: %.2f %c %.2f = %.2f\n", num1, operator, num2, result);

        input.close();
    }
}
