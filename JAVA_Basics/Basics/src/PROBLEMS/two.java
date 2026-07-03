package PROBLEMS;
import java.util.*;
public class two {

    public static int[] twosum(int target){
        int[] arr = {10,20,30,10,40};

        for(int i = 0 ; i<arr.length ; i++){
            for(int j = 1 ; j<arr.length-1 ; j++){
                if(target == arr[i] + arr[j]){
                    return new int[] {i,j};
                }
            }
        }

        return new int[] {};

    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Target Number :");
        int target = input.nextInt();
        int[] result = twosum(target);
        System.out.println(result[0],result[1]);
    }
}