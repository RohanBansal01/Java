import java.util.Scanner;

public class Pattern4 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the No. of Rows");
        int row = s.nextInt();
        System.out.println("Enter the Number of Columns");
        int columns = s.nextInt();
        for(int i = 1; i<=row; i++){

            for ( int j = 1; j<=columns;j++){

                System.out.print("("+ i +"," +j+")");
                System.out.print(" ");
            }
            System.out.println( );
            
        }
        s.close();

    }
    
}