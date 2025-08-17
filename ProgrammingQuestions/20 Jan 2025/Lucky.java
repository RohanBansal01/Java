import java.util.Scanner;

public class Lucky {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter your Number : ");
        int a = s.nextInt();
        int rem = a % 5;
        switch (rem) {
            case 0 :
                System.out.println("You are Lucky");
                break;
        
            default:
                
                break;
        }
        s.close();


    }
    
}
