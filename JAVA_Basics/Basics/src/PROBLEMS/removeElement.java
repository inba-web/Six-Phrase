// Remove a Particular Element 
package PROBLEMS;

public class removeElement {

    static void func(int[] arr, int k) {

        int j = 0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] != k){
                arr[j] = arr[i];
                j++;
            }
        }
        
        for (int i = 0; i < j; i++)
            System.out.print(arr[i] + " ");

    }

    public static void main(String[] args) {
        int[] arr = { 3, 2, 2, 3 };
        int k = 3;

        func(arr, k);
    }
}