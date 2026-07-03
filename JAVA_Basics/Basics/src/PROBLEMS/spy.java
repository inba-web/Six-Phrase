package PROBLEMS;
import java.util.*;
public class spy {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter Any Number :");
        int n = input.nextInt();
        int add = 0 , mul = 1;
        while(n!=0){
            mul = mul*(n%10);
            add = add+(n%10);
            n/=10;
        }

        if(mul == add){
            System.out.println("Spy Number");
        }
        else{
            System.out.println("Not a Spy Number");
        }
    }
}