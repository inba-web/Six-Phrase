package PROBLEMS;
import java.util.*;
public class TwoArray {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[][] arr = new int [3][3];
        for(int i = 0 ; i<3 ; i++){
            for(int j = 0 ; j<3 ; j++){
                System.out.print("Give element for  [" + i + "][" + j + "] : " );
                arr[i][j] = input.nextInt();
            }
        }
        printArray(arr);
        printSum(arr);
    }    


    public static void printArray(int arr[][]){

        System.out.println("Array Elements :");
        for(int i = 0 ; i<3 ; i++){
            for(int j = 0 ; j<3 ; j++){
                System.out.print(arr[i][j]+" ");
            }System.out.println();
        }
    }

    public static void printSum(int arr[][]){
    
        int sum = 0;
        for(int i = 0 ; i<3 ; i++){
            for(int j = 0 ; j<3 ; j++){
                sum += arr[i][j];
            }
        }

        System.out.println("The Sum Of The Given 2D Array Elements Value : " +sum );

    }
}