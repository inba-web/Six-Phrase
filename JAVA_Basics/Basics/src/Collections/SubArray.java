package Collections;

public class SubArray {

    public static void main(String[] arr) {
        int n = arr.length;
        int sum = 0;

        for(int start = 0 ; start < n ; start++){

            for(int end = start ; end < n ; end++){
                System.out.println("[");

                for(int i = start ; i <= end ; i++){
                    System.out.println(arr[i]);

                    if(i < end) System.out.println(", ");
                }
            System.out.println("J");
        }
    }
}
}