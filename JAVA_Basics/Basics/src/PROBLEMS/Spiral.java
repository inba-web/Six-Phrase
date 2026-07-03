package PROBLEMS;
import java.util.*;
public class Spiral {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int row = input.nextInt();
        int col = input.nextInt();

        int[][] arr = new int[row][col];
        for(int i = 0 ; i<row ; i++){
            for(int j = 0 ; j<col ; j++){
                arr[i][j] = input.nextInt();
            }
        }


        for(int i = 0 ; i<row ; i++){
            for(int j = 0 ; j<col ; j++){
                System.out.print(arr[i][j]+" ");
            }System.out.println();
        }

        int top = 0, left = 0 ,right = arr[0].length-1,bottom = arr.length-1;
        for(int i = )
    }
}