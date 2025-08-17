import java.util.Scanner;

public class PalindromeNumber {
    public static boolean isPalindrome(int num) {
        int original = num;  // Store the original number
        int reversed = 0;
        
        while (num != 0) {
            int digit = num % 10;  // Extract last digit
            reversed = reversed * 10 + digit; // Build reversed number
            num /= 10; // Remove last digit
        }

        return original == reversed; // Fixed syntax error
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        scanner.close();

        if (isPalindrome(num)) {
            System.out.println(num + " is a Palindrome!");
        } else {
            System.out.println(num + " is NOT a Palindrome.");
        }
    }
}
