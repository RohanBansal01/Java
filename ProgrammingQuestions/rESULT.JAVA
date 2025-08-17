class rESULT {

    /*
     * Complete the 'is_tech_number' function below.
     *
     * The function is expected to return a STRING.
     * The function accepts INTEGER n as parameter.
     */

    public static String is_tech_number(int n) {
         int temp = num, count = 0;

        
        while (temp > 0) {
            count++;
            temp /= 10;
        }

        if (count % 2 != 0) {
            return  "No, it is not a Tech number";
        }

        
        int divisor = 1;
        for (int i = 0; i < count / 2; i++) {
            divisor *= 10;  
        }

        
        int firstHalf = num / divisor;  
        int secondHalf = num % divisor; 
        int sum = firstHalf + secondHalf;
        int square = sum * sum;
 
        if (square == num) {
            return "Yes, it is a Tech number";
        } else {
            return "No, it is not a Tech number";
        }
    }
