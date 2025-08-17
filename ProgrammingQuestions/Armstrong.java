import java.util.Scanner;

public class Armstrong {
    
    // Function to count the number of digits in a number
    public static int countDigits(int n) {
        int count = 0;
        while (n != 0) {
            count++;
            n /= 10; // Remove last digit
        }
        return count;
    }
    // Function to calculate power (base^exponent)
    public static int power(int base, int exponent) {
        int result = 1;
        for (int i = 0; i < exponent; i++) {
            result *= base;
        }
        return result;
    }


    public static boolean isArmstrong(int num) {
        int original = num;  
        int numDigits = countDigits(num); 
        int sum = 0;

        while (num != 0) {
            int digit = num % 10;  // Extract last digit (base)
            sum += power(digit, numDigits); // Compute digit^numDigits
            num /= 10;  // Remove last digit
        }

        return sum == original; // Check Armstrong condition
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        scanner.close();

        if (isArmstrong(num)) {
            System.out.println(num + " is an Armstrong number!");
        } else {
            System.out.println(num + " is NOT an Armstrong number.");
        }
    }
}
