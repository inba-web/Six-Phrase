package src.patterns;
import java.util.*;
public class Butterfly {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Any Number :");
        int n = input.nextInt();

          // first half

        for(int i = 1 ; i<=n ; i++){
            for(int j = 1 ; j<=i ; j++){
                System.out.print("*");
            }

            for(int k = 1 ; k<=2*(n-i) ; k++){
                System.out.print(" ");
            } 
            
            for(int j = 1 ; j<=i ; j++){
                System.out.print("*");
            }
            System.out.println();
        }

          // second half

        for(int i = n-1 ; i>=0 ; i--){
            for(int j = 1 ; j<=i ; j++){
                System.out.print("*");
            }
            for(int k = 1 ; k<=2*(n-i) ; k++){
                System.out.print(" ");
            }
            for(int j = 1 ; j<=i ; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
