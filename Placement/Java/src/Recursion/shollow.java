package src.Recursion;
import java.util.Scanner;
public class shollow {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Any Number :");
        int n = input.nextInt(); // n = 5

        for(int i = 1 ; i<=n ; i++){
            for(int j = 1 ; j<=n ; j++){

                if(i == 1 || j == 1 || i == n || j == n || i == j || i+j == n+1){
                    System.out.print("* ");
                }

                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
