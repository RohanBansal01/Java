import java.util.Scanner;

public class Pattern{
public static void main(String[] args) {
    Scanner s = new Scanner(System.in);
    System.out.println("Tell no. of of time you want to print star");
    int a = s.nextInt();
    for(int i = 0; i<a; i++){
        System.out.print("* ");

    }
    s.close();
}
}