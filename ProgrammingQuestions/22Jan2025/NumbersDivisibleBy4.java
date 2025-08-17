public class NumbersDivisibleBy4 {
    public static void main(String[] args) {
        int i = 1; // Start from 1
        while (i <= 30) {
            if (i % 4 == 0) {
                System.out.print(i + " ");
            }
            i++; // Increment by 1
        }
    }
}
