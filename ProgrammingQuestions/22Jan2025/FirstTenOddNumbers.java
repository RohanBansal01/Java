public class FirstTenOddNumbers {
    public static void main(String[] args) {
        int count = 0; // To count how many odd numbers are printed
        int number = 1; // Starting from the first odd number

        do {
            System.out.println(number);
            number += 2; // Increment by 2 to get the next odd number
            count++;
        } while (count < 10); // Loop until 10 odd numbers are printed
    }
}
