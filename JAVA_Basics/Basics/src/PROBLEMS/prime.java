package PROBLEMS;
import java.util.*;

public class Prime {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Any Number : ");
        int n = input.nextInt();        

        for(int i = 1 ; i<=n ; i++){ 
            if(isPrime(i))
            System.out.print(i+" ");
        }

        input.close();
    }

    public static  boolean isPrime(int n){
        if(n<=1) return false;
        if(n == 2) return true;
        if(n % 2 == 0) return false;

        for(int i = 3 ; i*i <= n ; i+=2){
            if(n % i == 0) return false;
        }
        
        return true;
    }
}