package PROBLEMS;

public class SpiralMatrix {

    public static void main(String[] args) {
        int[][] a = {    
            {1,  2,  3,  4},
            {14,15, 16, 5},
            {13,20, 17, 6},
            {12,19, 18, 7},
            {11,10,  9, 8}  
        };

        int rowStart = 0, rowEnd = a.length;
        int colStart = 0, colEnd = a[0].length;

        System.out.println("Array Elements :");
        for(int i = 0 ; i<5 ; i++){
            for(int j = 0 ; j<4 ; j++){
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }

        System.out.println("Spiral Matrix : ");
        while (rowStart < rowEnd && colStart < colEnd) {
            // Top row (left to right)
            for (int i = colStart; i < colEnd; i++) {
                System.out.print(a[rowStart][i] + " ");
            }
            rowStart++;

            // Right column (top to bottom)
            for (int i = rowStart; i < rowEnd; i++) {
                System.out.print(a[i][colEnd - 1] + " ");
            }
            colEnd--;

            // Bottom row (right to left)
            if (rowStart < rowEnd) {
                for (int i = colEnd - 1; i >= colStart; i--) {
                    System.out.print(a[rowEnd - 1][i] + " ");
                }
                rowEnd--;
            }

            // Left column (bottom to top)
            if (colStart < colEnd) {
                for (int i = rowEnd - 1; i >= rowStart; i--) {
                    System.out.print(a[i][colStart] + " ");
                }
                colStart++;
            }
        }
    }
}
