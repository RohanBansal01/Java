public class MoveZeroes{
 
    public static void main(String[] args){
        int[] arr = {1,0,3,0,4};
        int[] arr2 = {0,0,0,0,0}; //  or you can use int[] arr2 = new int[arr.length];
        int j =0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
                arr2[j] =arr[i];
                j++;
            }
        }
        for (int num : arr2){
            System.out.print(num +" ");
        }

    
}
}