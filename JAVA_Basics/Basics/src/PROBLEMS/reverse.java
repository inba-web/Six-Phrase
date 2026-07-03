package PROBLEMS;
import java.util.*;
public class reverse {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Any Number :");
        int n = input.nextInt();
        int reverse = 0;

        while(n!=0){
            reverse = reverse*10+(n%10);
            n/=10;
        }

        System.out.println(reverse);
    }
}