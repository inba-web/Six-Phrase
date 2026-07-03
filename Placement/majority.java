import java.util.*;
public class majority {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter The Size Of The Array :");
        int size = input.nextInt();
        int arr[] = new int[size];
        int flag = 0, count = 0;
        for(int i = 0 ; i<size ; i++){
            System.out.print("Enter Array Element : " + (i+1) + " :");
            arr[i] = input.nextInt();
        }

        for(int i = 0 ; i<size ; i++){
            for(int j = 0 ; j<size ; j++){
                if(arr[i] == arr[j]){
                    count+=1;
                }
            }
            if(count>size/2){
                System.out.print(arr[i]);
            }

            count = 0;
        }
        

    }
}
