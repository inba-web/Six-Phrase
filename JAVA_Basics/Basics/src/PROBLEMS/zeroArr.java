package PROBLEMS;
import java.util.*;
public class zeroArr {
    public static void printArray(int[]arr){
        for(int i : arr){
            System.out.print(i+" ");
        }System.out.println();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] arr = {1,2,3,4,5};
        int[] arr2 = new int[10];

        System.out.println("Array 1 : ");
        printArray(arr);

        for (int i = 0; i < arr2.length; i++) {
            if (i < arr.length) {
                arr2[i] = arr[i];
            }else{
                System.out.print("Enter Element For  "+ (i+1)+" : ");
                arr2[i] = input.nextInt();
            }
        }

        System.out.println("Array Elements : ");
        printArray(arr2); 

    }
}
