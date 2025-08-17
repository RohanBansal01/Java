import java.util.Scanner;
public class Grading {
        public static void main(String[] args) {
            Scanner s = new Scanner(System.in);
            System.out.println("Enter your marks");
            int a = s.nextInt();
            if (a>= 90 && a<=100){
                System.out.println("GRADE A");
            }
            else if (a>= 75 && a<=89){
                System.out.println("GRADE B");
            }
            else if (a>= 55 && a<= 74){
                System.out.println("GRADE C");
            }
            if (a>= 35 && a<= 54){
                System.out.println("GRADE D");
            }
            else {
                System.out.println("You failed the Exam");
            } 
            s.close();
        }
    }
    

