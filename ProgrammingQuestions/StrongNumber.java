public class StrongNumber {
    // Function to calculate the factorial of a number
    public static int factorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    public static boolean isStrongNumber(int num) {
        int original = num;  
        int sum = 0;

        while (num != 0) {
            int digit = num % 10; 
            sum += factorial(digit);  
            num /= 10;  
        }

        return sum == original;  
    }

    public static void main(String[] args) {
        int num = 145;  // Example number
        if (isStrongNumber(num)) {
            System.out.println(num + " is a Strong number.");
        } else {
            System.out.println(num + " is NOT a Strong number.");
        }
    }
}
