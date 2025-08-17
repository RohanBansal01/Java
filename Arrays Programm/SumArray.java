public class SumArray {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        int sum =0;

        System.out.print(" Sum of Array: ");
        for (int i=0 ;i < arr.length ; i++) {
            
            sum+=arr[i];
        }
        System.out.println(sum);
    }
}

