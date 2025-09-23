package Projects;

import java.util.Scanner;

public class CalcRunner {
    Scanner scanner = new Scanner(System.in);
    Calc calc = new Calc();

    public void run() {
        System.out.println("Enter first number:");
        double num1 = scanner.nextDouble();
        System.out.println("Enter operation (+, -, *, /, sqrt, ^):");
        String operation = scanner.next();
        double num2 = 0; // Initialize num2 to avoid uninitialized variable error
        if (!operation.equals("sqrt")) {
            System.out.println("Enter second number (if needed):");
            num2 = scanner.nextDouble();
        }
        double result = 0;
        switch (operation) {
            case "+":
                result = calc.adder(num1, num2);
                break;
            case "-":
                result = calc.subtractor(num1, num2);
                break;
            case "*":
                result = calc.mutiplier(num1, num2);
                break;
            case "/":
                result = calc.divider(num1, num2);
                break;
            case "sqrt":
                result = calc.rooter(num1);
                break;
            case "^":
                result = calc.exponent(num1, num2);
                break;
            default:
                System.out.println("Invalid operation");
                return;
        }
        System.out.println(num1 + " " + operation + " " + (operation.equals("sqrt") ? "" : num2) + " = " + result);
    }

    public static void main(String[] args) {
        CalcRunner runner = new CalcRunner();
        runner.run();
    }
}
