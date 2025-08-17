import java.util.Scanner;

public class posneg {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter your number :");
        int num = s.nextInt();
        if (num>0){
            System.out.println( "(" + num +")" + " This number is Positive. ");
        }
        else if (num<0){
            System.out.println("(" + num + ")" +" This number is Negative .");
        }
        else{        System.out.println("This number is Zero");
    }
    s.close();
}
    
}