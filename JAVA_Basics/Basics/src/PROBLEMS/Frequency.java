package PROBLEMS;

public class Frequency {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 1, 4, 2, 3, 4, 4, 2 };
        int j;
        for (int i = 0; i < arr.length; i++) {
            int count = 0;
            for (j = 0; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }

            System.out.println(arr[i]+" : "+count);
        }
    }
}
