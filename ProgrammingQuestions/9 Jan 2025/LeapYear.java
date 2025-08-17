import java.util.Scanner;
class LeapYear{
		public static void main(String[] args){
                System.out.println("Enter the Year : ");
                Scanner s = new Scanner(System.in);
                int year = s.nextInt();
                if ((year % 4 ==0 && year%100 !=0) || year%400==0){
				System.out.println("This is a Leap Year");}
		else{
				System.out.println("This is a  not Leap Year");}}}