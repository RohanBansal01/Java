public class FactorialOfNumber {
    public static void main(String[] args) {
        int number = 5; // The number to calculate factorial of
        int factorial = 1; // Initialize factorial to 1
        int i = 1; // Start from 1
        while (i <= number) {
            factorial *= i; // Multiply factorial by the current number
            i++; // Increment by 1
        }
        System.out.println("Factorial of " + number + " is: " + factorial);
    }
}

