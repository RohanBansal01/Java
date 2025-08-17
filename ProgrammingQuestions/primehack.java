class primehack {

    /*
     * Complete the 'isPrime' function below.
     *
     * The function is expected to return a STRING.
     * The function accepts INTEGER num as parameter.
     */

    public static String isPrime(int num) {
        if (num <= 1) return "not prime";  
        if (num == 2 || num == 3) return "prime";  
        if (num % 2 == 0 || num % 3 == 0) return "not prime";  
        
        
        for (int i = 5; i * i <= num; i += 6) {
            if (num % i == 0 || num % (i + 2) == 0) {
                return "not prime";
            }
        }
        
        return "prime";  
    }

}
