import java.util.Scanner;
class Iseven{
		public static void main(String[] args){
                System.out.println("Enter the Number : ");
                Scanner s = new Scanner(System.in);
                int num = s.nextInt();
                if (num % 2 ==0 ){
				System.out.println("This is a Even");}
		else{
				System.out.println("This is Odd");}}}