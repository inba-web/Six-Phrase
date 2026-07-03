import java.util.*;
public class sum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] arr = {5,2,3,4,5};

        int min = arr[0];

        for(int i = 1 ; i<arr.length ; i++){
            if(min>arr[i]){
                min = arr[i];
            }
        }

        System.out.println("Minimum Element In The Array :"+min);
    }
}
