import java.util.Scanner;

public class Arithmetic {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the Input 1");
        int a = s.nextInt();
        System.out.println("Enter the Input 2");
        int b = s.nextInt();
        System.out.println("Enetr the Choice");
        System.out.println("1. Addition");
        System.out.println("2. Subtratction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");

        int choose = s.nextInt();
        switch (choose) {
            case 1:
            System.out.println(a+b);
            break;
            case 2:
            System.out.println(a-b);
            break;
            case 3:
            System.out.println(a*b);
            break;
            case 4:
            System.out.println(a/b);
            break;
        
            default:
            System.out.println("Enter the valid choice");
                break;
        }
        s.close();
    }
    
}
