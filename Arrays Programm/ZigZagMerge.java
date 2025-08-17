public class ZigZagMerge {
    public static void main(String[] args) {
        int[] arr1 = {1, 3, 5, 7}; 
        int[] arr2 = {2, 4, 6};    
        
        
        int[] result = mergeZigZag(arr1, arr2);
        
       
        System.out.println("Merged Array in Zig-Zag Manner:");
        for (int num : result) {
            System.out.print(num + " ");
        }
    }
    
    public static int[] mergeZigZag(int[] arr1, int[] arr2) {
        int len1 = arr1.length; 
        int len2 = arr2.length; 
        int[] result = new int[len1 + len2]; 
        
        int i = 0, j = 0, k = 0;
        
        
        while (i < len1 && j < len2) {
            result[k++] = arr1[i++]; 
            result[k++] = arr2[j++]; 
        }
        
        
        while (i < len1) {
            result[k++] = arr1[i++];
        }
        
        
        while (j < len2) {
            result[k++] = arr2[j++];
        }
        
        return result;
    }
}