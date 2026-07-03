//Second Largest Element In The Array
import java.util.*;
public class Second {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Size Of The Array : ");
        int size = input.nextInt();
        int arr[] = new int[size];
        for(int i = 0 ; i<size ; i++){
            System.out.print("Enter Array Element For " + (i+1) + " :");
            arr[i] = input.nextInt();
        }

        int highest = arr[0]; //0    -214..
        int secondhighest = arr[0]; //0    -214..

        for(int i = 0 ; i<size ; i++){
            if(arr[i]>highest){      // 1,2,3,4,5
                highest = arr[i];
            }

            else if(arr[i]<highest && arr[i]>secondhighest){
                secondhighest = arr[i];
            }
        }
        System.out.println("Second Highest Element Is : " + secondhighest);
    }
}
