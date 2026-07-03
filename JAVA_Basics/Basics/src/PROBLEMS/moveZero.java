package PROBLEMS;

public class moveZero {

    public static void main(String[] args) {
        int count = 0;
        int arr[] = {1,0,2,0,4};
        for(int i = 0 ; i<arr.length ; i++){
            if(arr[i] != 0){
                int temp = arr[i];
                arr[i] = arr[count];
                arr[count] = temp;
                count+=1;
            }
        }
        for(int i : arr){
            System.out.print(i+" ");
        }
    }
}