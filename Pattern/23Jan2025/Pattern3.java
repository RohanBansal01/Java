import java.util.Scanner;

public class Pattern3 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the Size of Square");
        int rc= s.nextInt();


        for(int i = 1; i<=rc; i++){

            

            for ( int j = 1; j<=rc;j++){

                if( (i ==1) || (i==rc) || (j==1)||(j==rc)){
                    System.out.print("*");

                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
            
        }
        s.close();

    }
    
}