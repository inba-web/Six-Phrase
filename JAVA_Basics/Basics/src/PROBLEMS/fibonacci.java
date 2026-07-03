package PROBLEMS;
import java.util.Scanner;
public class fibonacci {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of terms: ");
        int num = input.nextInt();
        int n1 = 0, n2 = 1;

        if(num == 1){
            System.out.print("Fibonacci Series: "+n1);
        }
        else if(num == 2){
            System.out.print("Fibonacci Series: "+n1+", "+n2);            
        }
        else if(num<=0){
            System.out.print("Please enter a positive integer.");
        }
        else{
            System.out.print("Fibonacci Series: "+n1+", "+n2+", ");
            for(int i = 3 ; i<=num ; i+=1){
                int n3 = n1+n2;
                if(i == num){
                System.out.print(n3);
                }
                else{
                System.out.print(n3+", ");
                }
                n1 = n2;
                n2 = n3;
                
            }
        }
    }
}
