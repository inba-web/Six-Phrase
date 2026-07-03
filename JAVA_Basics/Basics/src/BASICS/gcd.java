import java.util.*;
public class gcd {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Number 1 :");
        int a = input.nextInt();
        System.out.print("Enter Number 2 :");
        int b = input.nextInt();
        int gcd = 1;
        for(int i = 1 ; i<=a  && i<=b; i++){
            if(a % i == 0 && b % i == 0){
                gcd = i;
            }
        }
        
        System.out.println("GCD Of "+a+" and "+b+" is: "+gcd);
    }
}