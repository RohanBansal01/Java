public class CharArray {
    
    public static void main(String[] args) {
        char [] [] array = new char [4] [4];
        array[0][0] ='a';
        array[0][1]='b';
        array[0][2]='c';
        array[1][0]='d';
        array[1][1]='e';
        array[1][2]='f';
        array[2][0]='g';
        array[2][1]='h';
        array[2][2]='i';
        
        for ( int i =0; i<=array.length-1; i++){
            for ( int j =0;j<=array.length-1;j++){
                System.out.print(array[i][j]+" ");
            }
            System.out.println();

        }
    }
}
