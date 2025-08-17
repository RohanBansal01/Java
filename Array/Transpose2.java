public class Transpose2{
    public static int[][] transpose(int arr[][]){
        int rows = arr.length;
        //int columns =arr[0].length;
        //int[][] transposematrix = new int[columns][rows];
        
            for ( int i =0; i<rows; i++){
                for ( int j =i+1;j< rows;j++){
                    int temp = arr[i][j];
                    arr[i][j]=arr[j][i];
                    arr[j][i] = temp;
                }
            }
        return arr;

    }

    public static void main(String[] args) {
        int [][] arr = {{1,2,3},{4,5,6},{7,8,9}};
        int[][] tmatrix = transpose(arr);
        PrintArray.Print(tmatrix,arr.length, arr[0].length);;




        
    }

}
