import java.util.Scanner;

public class EvenNumberCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Input a number
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        
        // Use the conditional operator to check if the number is even or not
        String result = (number % 2 == 0) ? "Even" : "Odd";
        
        // Output the result
        System.out.println("The number is: " + result);
        
        scanner.close();
    }
}
