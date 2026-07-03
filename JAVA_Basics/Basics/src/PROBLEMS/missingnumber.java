package PROBLEMS;

public class missingnumber {

    public static void main(String[] args) {
        int[] arr = {1,2,4,5};
        int n = arr.length;
        int expectedSum = n*(n+1)/2;
        int actualSum = 0;

        for(int num : arr){
            actualSum+=num;
        }
        System.out.println(arr.length);
        System.out.println("Missing Number : "+(actualSum-expectedSum));
    }
}