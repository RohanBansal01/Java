public class LongArray {
    
    public static void main(String[] args) {
        long [] [] array = new long [4] [4];
        array[0][0] =347375935;
        array[0][1]=373429234;
        array[0][2]=342879632;
        array[1][0]=38237893;
        array[1][1]=827734782;
        array[1][2]=32789232;
        array[2][0]=9342890;
        array[2][1]=32982398;
        array[2][2]=4329282;
        
       /* for ( int i =0; i<=array.length-1; i++){
            for ( int j =0;j<=array.length-1;j++){
                System.out.print(array[i][j]+" ");
            }
            System.out.println();

        }*/

        for (int[] row : array) {
            for (int value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }
        
    }
}