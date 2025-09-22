import java.util.Scanner;

public class Calculator {
    
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("    Welcome to Java Console Calculator");
        System.out.println("========================================");
        System.out.println();
        
        boolean continueCalculating = true;
        
        while (continueCalculating) {
            try {
                displayMenu();
                
                System.out.print("Enter your choice (1-5): ");
                int choice = scanner.nextInt();
                scanner.nextLine();
                
                switch (choice) {
                    case 1:
                        performAddition();
                        break;
                    case 2:
                        performSubtraction();
                        break;
                    case 3:
                        performMultiplication();
                        break;
                    case 4:
                        performDivision();
                        break;
                    case 5:
                        System.out.println("Thank you for using the calculator. Goodbye!");
                        continueCalculating = false;
                        break;
                    default:
                        System.out.println("Invalid choice! Please enter a number between 1 and 5.");
                }
                
                if (continueCalculating) {
                    System.out.println();
                    System.out.println("----------------------------------------");
                    System.out.println();
                }
                
            } catch (Exception e) {
                System.out.println("Error: Invalid input! Please enter valid numbers.");
                scanner.nextLine();
            }
        }
        
        scanner.close();
    }
    
    private static void displayMenu() {
        System.out.println("Please select an operation:");
        System.out.println("1. Addition (+)");
        System.out.println("2. Subtraction (-)");
        System.out.println("3. Multiplication (*)");
        System.out.println("4. Division (/)");
        System.out.println("5. Exit");
    }
    
    private static void performAddition() {
        System.out.println("\n--- ADDITION ---");
        double num1 = getNumber("Enter first number: ");
        double num2 = getNumber("Enter second number: ");
        double result = add(num1, num2);
        System.out.println("Result: " + num1 + " + " + num2 + " = " + result);
    }
    
    private static void performSubtraction() {
        System.out.println("\n--- SUBTRACTION ---");
        double num1 = getNumber("Enter first number: ");
        double num2 = getNumber("Enter second number: ");
        double result = subtract(num1, num2);
        System.out.println("Result: " + num1 + " - " + num2 + " = " + result);
    }
    
    private static void performMultiplication() {
        System.out.println("\n--- MULTIPLICATION ---");
        double num1 = getNumber("Enter first number: ");
        double num2 = getNumber("Enter second number: ");
        double result = multiply(num1, num2);
        System.out.println("Result: " + num1 + " * " + num2 + " = " + result);
    }
    
    private static void performDivision() {
        System.out.println("\n--- DIVISION ---");
        double num1 = getNumber("Enter dividend: ");
        double num2 = getNumber("Enter divisor: ");
        
        if (num2 == 0) {
            System.out.println("Error: Division by zero is not allowed!");
            return;
        }
        
        double result = divide(num1, num2);
        System.out.println("Result: " + num1 + " / " + num2 + " = " + result);
    }
    
    private static double getNumber(String prompt) {
        double number;
        while (true) {
            try {
                System.out.print(prompt);
                number = scanner.nextDouble();
                break;
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a valid number.");
                scanner.nextLine();
            }
        }
        return number;
    }
    
    public static double add(double a, double b) {
        return a + b;
    }
    
    public static double subtract(double a, double b) {
        return a - b;
    }
    
    public static double multiply(double a, double b) {
        return a * b;
    }
    
    public static double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero is not allowed!");
        }
        return a / b;
    }
}

