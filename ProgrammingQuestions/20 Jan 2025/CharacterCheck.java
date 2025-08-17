import java.util.Scanner;

public class CharacterCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.print("Enter a character: ");
        char ch = scanner.next().charAt(0);

      
        switch (Character.getType(ch)) {
            case Character.UPPERCASE_LETTER:
            case Character.LOWERCASE_LETTER:
                System.out.println(ch + " is an Alphabet.");
                break;
            case Character.DECIMAL_DIGIT_NUMBER:
                System.out.println(ch + " is a Number.");
                break;
            default:
                System.out.println(ch + " is a Special Character.");
                break;
        }

        scanner.close();
    }
}