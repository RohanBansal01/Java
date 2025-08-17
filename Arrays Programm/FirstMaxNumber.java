
public class FirstMaxNumber {
    public static void main(String[] args) {
        int[] arr = {10, 5, 20, 15, 25}; // Input array
        
        // Find the first maximum number
        int max = findFirstMax(arr);
        
        // Print the result
        System.out.println("First maximum number in the array: " + max);
    }
    
    public static int findFirstMax(int[] arr) {
        if (arr.length == 0) {
            System.out.println("Array is empty!");
            return -1; // Return -1 to indicate an empty array
        }
        
        int max = arr[0]; // Assume the first element is the maximum
        
        // Traverse the array to find the maximum element
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i]; // Update max if a larger element is found
            }
        }
        
        return max;
    }
}
public static void main(String[] args) {
    int[] arr = {10, 5, 20, 15, 25}; // Input array
    
    // Find the first maximum number
    int max = findFirstMax(arr);
    
    // Print the result
    System.out.println("First maximum number in the array: " + max);
}