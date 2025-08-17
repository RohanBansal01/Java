import java.util.Scanner;

public class Pattern4 {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the no.");
        int n = s.nextInt();
        
         for(int i=1; i<= n; i++){
            char a = 'A';
            for(int j = 1 ; j<=i;j++){
                System.out.print(a+" ");
                a++;
            }
            System.out.println( );
            
         }
         s.close();
    }
}



/*Enter the no.
10
A
A B
A B C
A B C D
A B C D E
A B C D E F
A B C D E F G
A B C D E F G H
A B C D E F G H I
A B C D E F G H I J */