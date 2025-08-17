public class Demo4 {

    public static void x() {
        int n = 5;
        short m = 10;

        if (n > m)  // Correct: condition in parentheses
            System.out.println("true");
        else if (n < m)  // Correct: condition in parentheses
            System.out.println("false");
        else
            System.out.println("Error");
    }

    public static void main(String[] args) {
        x();
    }
}
