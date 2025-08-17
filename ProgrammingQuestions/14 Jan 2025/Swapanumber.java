import java.util.Scanner;

public class Swapanumber {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the Value of 1s 1st Variable : ");
        int num1 = s.nextInt();
        int temp = 0;
        System.out.print("Enter the value of 2nd Variable :");
        int num2 = s.nextInt();
        temp = num1;
        num1 = num2;
        num2=temp;
        System.out.println();
        System.out.println(num1 +" The Value of 1st Variable");
        System.out.println(num2 +" The Value of 2nd Variable");
        System.out.println("As we can see that number in swap"); 
        s.close();
    }
    
}
