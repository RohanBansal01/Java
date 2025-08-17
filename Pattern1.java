public class Pattern1 {
    public static void main(String[] args) {
        int rows = 5;
        int[][] mat = new int[rows][rows];
        int num = 1;

        // Fill the matrix diagonally starting from top-left to bottom-right
        for (int d = 0; d < rows; d++) {
            int row = d;
            int col = 0;
            while (row >= 0 && col <= d) {
                mat[row][col] = num++;
                row--;
                col++;
            }
        }

        // Print only lower triangle
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }
}
