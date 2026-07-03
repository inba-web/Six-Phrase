package PROBLEMS;

public class isHappy {

    static class Solution {
    public boolean isHappy(int n) {
        while(n != 1 && n != 4){   
            int sum = 0;
            while(n != 0){         
                sum += (n % 10) * (n % 10);
                n /= 10;
            }
            n = sum;               
        }
        return n == 1;
    }
}

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.isHappy(7)
);
    }
}