package PROBLEMS;
import java.util.Scanner;
public class count {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Any Number :");
        int n = input.nextInt();

        int count = 0;
        int real = n;
        while(n!=0){
            count+=1;
            n/=10;
        }

        System.out.println(real+" count is :"+count);
    }
}