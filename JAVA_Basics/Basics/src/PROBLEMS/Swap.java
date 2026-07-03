package PROBLEMS;

public class Swap {
    public static void main(String[] args) {
        int a = 10, b = 8;

        // Swap logic
        a = a + b;  // a = 10 + 8 = 18
        b = a - b;  // b = 18 - 8 = 10
        a = a - b;  // a = 18 - 10 = 8

        // Print result
        System.out.println("a = " + a + ", b = " + b);

        Solution sol = new Solution();
        sol.moveZeroes(int[1,0,2,3,0,4]nums);
    }
}
