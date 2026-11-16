package Conversion;

import java.util.Scanner;

public class Conversion {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {

            System.out.println("\nNUMBER SYSTEM CONVERTER");
            System.out.println("-----------------------");
            System.out.println("1. Convert FROM Decimal");
            System.out.println("2. Convert TO Decimal");
            System.out.println("3. Quit");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    fromDecimal(scanner);
                    break;

                case "2":
                    convertToDecimal(scanner);
                    break;

                case "3":
                    running = false;
                    break;

                default:
                    System.out.println("Invalid selection.");
            }
        }

        scanner.close();
        System.out.println("GOODBYE!");
    }


        public static void fromDecimal(Scanner scanner) {

        System.out.print("Enter a decimal number: ");

        try {
            int num = Integer.parseInt(scanner.nextLine());

            if (num < 0) {
                System.out.println("Please enter a nonnegative integer.");
                return;
            }

            System.out.println("Binary:      " + decimalTo.result(num, 2));
            System.out.println("Octal:       " + decimalTo.result(num, 8));
            System.out.println("Hexadecimal: " + decimalTo.result(num, 16));

        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter an integer.");
        }
    }

        public static void convertToDecimal(Scanner scanner) {

        System.out.println("\nCONVERT TO DECIMAL");
        System.out.println("2. Binary");
        System.out.println("8. Octal");
        System.out.println("16. Hexadecimal");
        System.out.print("Select the input base: ");

        try {
            int base = Integer.parseInt(scanner.nextLine());

            if (base != 2 && base != 8 && base != 16) {
                System.out.println("Invalid base.");
                return;
            }

            System.out.print("Enter your number: ");
            String num = scanner.nextLine();

            int result = toDecimal.result(num, base);

            System.out.println("Decimal: " + result);

        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid integer.");

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid number: " + e.getMessage());
        }
    }

}