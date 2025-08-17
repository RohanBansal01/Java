import java.util.Scanner;

public class TechNumber {

    
    public static String checkTechNumber(int num) {
        int temp = num, count = 0;

        
        while (temp > 0) {
            count++;
            temp /= 10;
        }

        if (count % 2 != 0) {
            return num + " is NOT a Tech Number (Best Case - O(1)).";
        }

        
        int divisor = 1;
        for (int i = 0; i < count / 2; i++) {
            divisor *= 10;  
        }

        
        int firstHalf = num / divisor;  
        int secondHalf = num % divisor; 
        int sum = firstHalf + secondHalf;
        int square = sum * sum;
 
        if (square == num) {
            return num + " is a Tech Number (Worst Case - O(d)).";
        }
        else {
            return num + " is NOT a Tech Number (Average Case - O(d)).";
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println(checkTechNumber(123)); 
        System.out.println(checkTechNumber(1225)); 
        System.out.println(checkTechNumber(2025)); 
        System.out.print("Enter a number to check: ");
        int num = scanner.nextInt();
        scanner.close();

        System.out.println(checkTechNumber(num));
    }
}