import java.util.Scanner;
public class Solution {

    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        String A=sc.next();
        /* Enter your code here. Print output to STDOUT. */
        int len = A.length();
        for(int i = len-1 ; i>=0 ; i++){
            System.out.println(A[i]);
        }
    }
}


