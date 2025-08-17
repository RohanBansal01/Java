import java.util.Scanner;

public class Pattern5 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the No. of Rows");
        int row = s.nextInt();
        System.out.println("Enter the Number of Columns");
        int columns = s.nextInt();
        for(int i = 1; i<=row; i++){
            

            for ( int j = 1; j<=columns;j++){
                if ( i==1 || j==(columns/2)+1){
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
