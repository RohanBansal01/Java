public class BinarySearch {
    public static int BinarySearch(int arr[], int num){

    int start =0;
    int end = arr.length-1;
 
     while(start<=end){
        int mid = (start + end)/2;
        if (arr[mid] == num){
            return num;
        }
        if (arr[mid]<num){
            start = mid +1;
        }
        else{
            end = mid-1;
        }
     }
     return -1;
    
}

public static void main(String[] args) {
    int arr[] = {12,737,98,23,13};
    
    int result = BinarySearch(arr,98);
    if (result != -1){
        System.out.println("Found your Number in Array");
    }
    else{
        System.out.println("Number not found in array");
    }
}
}
