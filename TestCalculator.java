public class TestCalculator {
    
    public static void main(String[] args) {
        System.out.println("Testing Calculator Operations...");
        System.out.println("=================================");
        
        double num1 = 10.5;
        double num2 = 3.2;
        
        System.out.println("Addition Test:");
        System.out.println(num1 + " + " + num2 + " = " + Calculator.add(num1, num2));
        System.out.println();
        
        System.out.println("Subtraction Test:");
        System.out.println(num1 + " - " + num2 + " = " + Calculator.subtract(num1, num2));
        System.out.println();
        
        System.out.println("Multiplication Test:");
        System.out.println(num1 + " * " + num2 + " = " + Calculator.multiply(num1, num2));
        System.out.println();
        
        System.out.println("Division Test:");
        System.out.println(num1 + " / " + num2 + " = " + Calculator.divide(num1, num2));
        System.out.println();
        
        System.out.println("Division by Zero Test:");
        try {
            System.out.println(num1 + " / 0 = " + Calculator.divide(num1, 0));
        } catch (ArithmeticException e) {
            System.out.println("Caught exception: " + e.getMessage());
        }
        
        System.out.println();
        System.out.println("All tests completed successfully!");
    }
}
