import java.util.Arrays;

public class TransposeMatrix {
    public static void main(String[] args)
    {
        int row = 2;
        int col = 3;
        int [][] matrix = { {1,2,4},{7,8,9}};
        int [][] transpose = new int[col][row];
        for(int i=0; i<row; i++){
            for(int j=0; j<col; j++){
                transpose[j][i] = matrix[i][j];
            }
        }
        System.out.println("The given matrix is:"+Arrays.deepToString(matrix));
        System.err.println("The transpose matrix is:"+Arrays.deepToString(transpose));
    }
}
