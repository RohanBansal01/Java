import java.util.Scanner;

public class Pattern6 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the No. of Size");
        int size = s.nextInt();


        for(int i = 1; i<=size; i++){
            

            for ( int j = 1; j<=size;j++){
                if ( i==j || i+j==(size+1)){
                    System.out.print("* ");

                }
                else {
                    System.out.print("  ");

                }
            }
            System.out.println( );
            
        }
        s.close();

    }
    
}
