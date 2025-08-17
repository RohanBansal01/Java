public class SumofOddNumbers {
    public static void main(String[] args) {
        int i = 1;
        int sum = 0;
        while ( i <= 100){
            
            sum = i+sum;
            i=i+2;
        }
        System.out.println(sum);
    }
    
}
