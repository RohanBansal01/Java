import java.util.Scanner;

public class Checktype {
    /**
     * @param args
     */
    public static void main(String[] args) {
              
                Scanner s = new Scanner(System.in);
                System.out.println("Enter the character");
                char d = s.next().charAt(0);
                int ascii = (int)d;
                if((ascii>= 65 && ascii<=90) || (ascii>=97 && ascii<=122)){
                    if ((ascii ==  65)|| (ascii ==69) || (ascii ==73) || (ascii==79) || (ascii==85) || (ascii ==97) || (ascii ==  101) || (ascii ==105) || (ascii ==111) || (ascii==117)  ){
                    System.out.println("This is a vowel");
                    }
                    else{
                        System.out.println("This is a consoant");
                    }
                }
                else if ( ascii >= 48 && ascii <=57){
                    System.out.println("This is a Number");
                }
                else if ( (ascii>= 32 && ascii<=47) || (ascii>=58 && ascii<=64) || (ascii>= 91 && ascii<=96) || (ascii>=123 && ascii<=126)){
                    System.out.println("This is a Special Character");
                }
                else {
                    System.out.println("Enter the Vowel/Consonant/Number/Special Character Only");
                }
                s.close();
    }
}
                
    

