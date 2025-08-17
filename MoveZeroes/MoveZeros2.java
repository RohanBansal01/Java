public class MoveZeros2 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 0, 2, 0, 0, 0, 33, 21, 435, 643, 2};
        int z = 0; 

        for (int nonzero = 0; nonzero < arr.length; nonzero++) {
            if (arr[nonzero] != 0) {
                
                int temp = arr[nonzero];
                arr[nonzero] = arr[z];
                arr[z] = temp;
                z++; 
            }
        }

        
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
