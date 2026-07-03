package PROBLEMS;

public class removeDuplicates {

    public static int remove(int[] arr) {
        int i = 0;
        for (int j = 1; j < arr.length; j++) {  
            if (arr[i] != arr[j]) {
                arr[i + 1] = arr[j];
                i++;
            }
        }

        return i + 1;

    }

    public static void main(String[] args) {
        int[] arr = { 0, 0, 1, 1, 1, 2, 2, 3, 3, 4 };
        int len = remove(arr);
        for (int k = 0; k < len; k++)
            System.out.print(arr[k] + " ");

    }
}