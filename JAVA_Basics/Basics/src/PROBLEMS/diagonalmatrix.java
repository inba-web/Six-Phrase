package PROBLEMS;

public class diagonalmatrix {

    public static void main(String[] args) {
        int[][] matrix = {
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };

        System.out.println("Primary Diagonal :");
        for(int i = 0; i<matrix.length ; i++){
            System.out.print(matrix[i][i]+" ");
        }
        
        System.out.println("\nSecondary Diagonal :");
        for(int i = 0; i<matrix.length; i++){
            System.out.print(matrix[i][matrix.length - 1 - i] + " ");
        }

        // output:
        // Primary Diagonal: 1 5 9
        // Secondary Diagonal : 3 5 7
    }
}