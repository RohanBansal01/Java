public class Transpose{
    public static int[][] transpose(int arr[][]){
        int rows = arr.length;
        int columns =arr[0].length;
        int[][] transposematrix = new int[columns][rows];
        
            for ( int i =0; i<rows; i++){
                for ( int j =0;j< columns;j++){
                    transposematrix[i][j]=arr[j][i];
                }
            }
        return transposematrix;

    }

    public static void main(String[] args) {
        int [][] arr = {{1,2,3},{4,5,6},{6,7,8}};
        int[][] tmatrix = transpose(arr);
        PrintArray.Print(tmatrix,arr.length, arr[0].length);;




        
    }

}