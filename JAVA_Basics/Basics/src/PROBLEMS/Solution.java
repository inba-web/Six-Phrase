package PROBLEMS;
import java.util.*;
public class Solution {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[][] arr = new int[4][4];

        for(int i = 0 ; i<4 ; i++){
            for(int j = 0 ; j<4 ; j++){
                arr[i][j] = input.nextInt();
            }
        }

        for(int i = 0 ; i<4 ; i++){
            for(int j = 3 ; j>=0 ; j--){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
