import java.util.Scanner;

public class Divisibleby5 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter your number :");
        int num = s.nextInt();
        if (num%5 == 0){
            System.out.println( "(" + num +")" + " This number is divisible by 5. ");
        }
        else {
            System.out.println("(" + num + ")" +" This number is not divisible by 5 .");
        }
        s.close();
    
}
    
}