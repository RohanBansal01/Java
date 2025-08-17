import java.util.Scanner;

public class FibonacciInRange {
    public static void printFibonacciInRange(int low, int high) {
        int a = 0, b = 1;
        
        // Ensure that the first Fibonacci number in range is printed
        while (a < low) {
            int temp = a + b;
            a = b;
            b = temp;
        }

        // Print Fibonacci numbers in the given range
        while (a <= high) {
            System.out.print(a + " ");
            int temp = a + b;
            a = b;
            b = temp;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the lower bound: ");
        int low = sc.nextInt();
        System.out.print("Enter the upper bound: ");
        int high = sc.nextInt();
        sc.close();

        System.out.println("Fibonacci series in the range [" + low + ", " + high + "]:");
        printFibonacciInRange(low, high);
    }
}