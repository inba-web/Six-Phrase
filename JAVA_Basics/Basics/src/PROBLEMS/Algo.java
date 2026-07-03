package PROBLEMS;

public class Algo {

    public static void main(String[] args) {
        // int[][] a = { {1,2,3,4},
        //               {14,15,16,5},
        //               {13,20,17,6},
        //               {12,19,18,7},
        //               {11,10,9,8}};

        int[][] a = {
            {1,2,3},
            {4,5,6,},
            {7,8,9},
            {10,11,12,13}
        };

        int rowStart = 0,rowEnd = a.length;
        int colStart = 0,colEnd = a[0].length;
        System.out.println("Row End :"+rowEnd); // 5
        System.out.println("Column End :"+colEnd); // 4

        System.out.println("2D Array Elements : ");
        for(int i = rowStart ; i<rowEnd ; i++){
            for(int j = colStart ;j<colEnd ; j++){
                System.out.print(a[i][j]+" ");
            }System.out.println();
        }

        System.out.println("Spiral Matrix : ");
        while(rowStart < rowEnd && colStart < colEnd){ 

            for(int i = colStart ; i < colEnd ; i++){
                System.out.print(a[rowStart][i]+" ");
            }
            rowStart++;

            for(int i = rowStart; i < rowEnd ; i++){
                System.out.print(a[i][colEnd-1]+" ");
            }
            colEnd--;

            for(int i = colEnd -1 ; i>=colStart ; i--){
                System.out.print(a[rowEnd - 1][i]+" ");
            }
            rowEnd--;

            for(int i = rowEnd - 1 ; i>=rowStart ; i--){
                System.out.print(a[i][colStart]+" ");
            }
            colStart++;
        }

    }
}