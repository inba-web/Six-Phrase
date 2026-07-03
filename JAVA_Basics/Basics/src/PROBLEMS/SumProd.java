package PROBLEMS;
import java.util.*;
public class SumProd {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter Any Number :");
        int n = input.nextInt();

        int sum = 0;
        int prod = 1;

        while(n != 0){
            sum = sum+(n%10);
            prod = prod*(n%10);
            n/=10;
        }
        int sol = prod-sum; 
        if(sol < 0){ 
            sol = sol*-1;
        }
        System.out.println(sol);
    }
}