public class Fibonacci {
    // Function to calculate nth Fibonacci number using iteration
    public static int fibonacci(int n) {
        if (n <= 1) {
            return n;
        }
        
        int a = 0, b = 1, c;
        
        for (int i = 2; i <= n; i++) {  // Loop runs up to 'n' to get the nth Fibonacci number
            c = a + b;  // Correct Fibonacci calculation
            a = b;
            b = c;
        }
        
        return b;  // Return nth Fibonacci number
    }

    public static void main(String[] args) {
        int n = 10;
        System.out.println("Fibonacci number at position " + n + " is: " + fibonacci(n));
    }
}

