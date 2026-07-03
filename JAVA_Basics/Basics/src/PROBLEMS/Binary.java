package PROBLEMS;
import java.util.*;

public class Binary {

    public static int bin(int[] arr, int x) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = (left + right) / 2;

            if(arr[mid] == x){
                return mid;                               
            }
            else if(x > arr[mid]){
                left = mid+1;
            }
            else if(x < arr[mid]){
                right = mid-1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Size Of The Array : ");
        int n = input.nextInt(), arr[] = new int[n];
        for (int i = 0; i < n; arr[i++] = input.nextInt());
        System.out.println("Element To Find : ");
        int x = input.nextInt();
        // Arrays.sort(arr);
        System.out.println(" Index : "+bin(arr, x));

    }
}
