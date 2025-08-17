import java.util.Scanner;

public class LargestofTwo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input two numbers
        System.out.print("Enter the first number: ");
        int num1 = scanner.nextInt();
        
        System.out.print("Enter the second number: ");
        int num2 = scanner.nextInt();
        
        // Use the conditional operator to determine the largest number
        int largest = (num1 > num2) ? num1 : num2;

        // Output the result
        System.out.println("The largest number is: " + largest);

        scanner.close();
    }
}
