import java.io.*;

class Result {
    /*
     * Complete the 'pyramidPattern' function below.
     * The function accepts INTEGER n as parameter.
     */
    public static void pyramidPattern(int n) {
        for (int i = 1; i <= n; i++) {
            // Print leading spaces
            for (int j = 0; j < n - i; j++) {
                System.out.print(" ");
            }
            // Print stars
            for (int j = 0; j < (2 * i - 1); j++) {
                System.out.print("*");
            }
            // Move to next line
            System.out.println();
        }
    }
}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        int num = Integer.parseInt(bufferedReader.readLine().trim());
        Result.pyramidPattern(num);
        bufferedReader.close();
    }
}
