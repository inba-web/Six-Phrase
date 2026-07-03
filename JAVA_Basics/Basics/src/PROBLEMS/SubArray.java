package PROBLEMS;
public class SubArray {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3}; // Example integer array
        int n = arr.length;
        for (int start = 0; start < n; start++) {   // Start index of subarray
            for (int end = start; end < n; end++) { // End index of subarray
                System.out.print("["); // Print opening bracket

                for (int i = start; i <= end; i++) { // Loop to print elements
                    System.out.print(arr[i]);

                    if (i < end) System.out.print(", "); // Print comma for separation
                }

                System.out.println("]"); // Print closing bracket
            }
        }
    }
}
