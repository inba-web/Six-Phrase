package PROBLEMS;
import java.util.*;
public class strong {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Any Number :");
        int n = input.nextInt();
        int strong = n;
        int sum = 0;
        while(n!=0){
            int mod = n%10;
            sum = sum+fact(mod);
            n/=10;
        }

        if(sum == strong){
            System.out.println("Strong Number");
        }else{
            System.out.println("Not a Strong Number");
        }
    }

    public static int fact(int n){
        int result = 1;
        for(int i = 1 ; i<=n ; i++){
            result = result*i;
        }
        return result;
    }
}