public class PrintArray {
    
    public static void Print(int arr[][],int rows, int columns){
        for ( int i =0; i<=arr.length-1; i++){
            for ( int j =0;j<=arr.length-1;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();

        }
    }
}
