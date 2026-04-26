import java.util.Scanner;

public class Calculator {

    public static void run() {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n=== CALCULATOR ===");

        System.out.print("Enter first number: ");
        double a = sc.nextDouble();

        System.out.print("Enter second number: ");
        double b = sc.nextDouble();

        System.out.print("Choose operation (+ - * /): ");
        char op = sc.next().charAt(0);

        double result;

        switch (op) {
            case '+':
                result = a + b;
                break;
            case '-':
                result = a - b;
                break;
            case '*':
                result = a * b;
                break;
            case '/':
                if (b == 0) {
                    System.out.println("Error: division by zero!");
                    return;
                }
                result = a / b;
                break;
            default:
                System.out.println("Unknown operation!");
                return;
        }

        System.out.println("Result: " + result);
    }
}