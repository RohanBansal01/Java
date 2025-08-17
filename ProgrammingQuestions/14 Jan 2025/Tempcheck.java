import java.util.Scanner;

public class Tempcheck {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the temperature :");
        int num = s.nextInt();
        if (num>0){
            System.out.println( "(" + num +")" + " The temperature is Hot. ");
        }
        else {
            System.out.println("(" + num + ")" +" This temperature is Cold .");
        }
        s.close();
    
}
    
}