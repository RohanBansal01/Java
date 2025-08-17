public class First20PowersOf2 {
    public static void main(String[] args) {
        int i = 1; // Counter for the first 20 powers
        int power = 1; // Start with 2^0, which is 1
        while (i <= 20) {
            System.out.print(power + " "); // Print the current power of 2
            power *= 2; // Multiply by 2 to get the next power
            i++; // Increment the counter
        }
    }
}
