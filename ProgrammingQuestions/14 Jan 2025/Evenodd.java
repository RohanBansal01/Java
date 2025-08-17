import java.util.Scanner;

public class Evenodd {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter your number :");
        int num = s.nextInt();
        if (num%2==0){
            System.out.println( "(" + num +")" + " This number is Even. ");
        }
        else{
            System.out.println("(" + num + ")" +" This number is ODD .");
        }
        s.close();
    }
    
}
