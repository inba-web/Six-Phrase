package PROBLEMS;

public class moveZeros {

    public static void main(String[] args) {
        int[] arr = {0,2,3,1,0,2,5,0};
        int j = 0;
        for(int i = 0 ; i<arr.length ; i++){
            if(arr[i] != 0){
                arr[j++] = arr[i];
            }
        }

        for(int i = j ; i<arr.length ; i++){
            arr[i] = 0;
        }



        for(int i = 0 ; i<arr.length ; i++){
            System.out.print(arr[i] + " "); 
        }
    }
}