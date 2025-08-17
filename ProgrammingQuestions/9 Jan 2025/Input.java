import java.util.Scanner;
class Input{
public static void main(String[] args){
     System.out.println("Enter the Word");
     Scanner s = new Scanner(System.in);
     String name = s.next();
     System.out.println(name);

     System.out.println("Enter the Paragraph");
     s.nextLine();
     String paragraph = s.nextLine();
     System.out.println(paragraph);


     System.out.println("Enter the Integer:");
     int num = s.nextInt();
     System.out.println(num);

     System.out.println("Enter the Double Integer:");
     double num2 = s.nextDouble();
     System.out.println(num2);

 System.out.println("Enter the Boolean:");
     boolean num3 = s.nextBoolean();
     System.out.println(num3);

 System.out.println("Enter the short");
     short num4 = s.nextShort();
     System.out.println(num4);

 System.out.println("Enter the Long:");
     long num5 = s.nextLong();
     System.out.println(num5);

 System.out.println("Enter the Float:");
     float num6 = s.nextFloat();
     System.out.println(num6);

 System.out.println("Enter the Character:");
     char character = s.next().charAt(0);
     System.out.println(character);


          

}
}