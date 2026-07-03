package src.patterns;
import java.util.*;
public class inverted {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Any Number :");
        int n = input.nextInt();

        for(int i = 1 ; i<=n ; i++){
            for(int k = 1 ; k<=(2*(n-i)) ; k++){
                System.out.print(" ");
            }
            for(int j = 1 ; j<=i ; j++){
                System.out.print(" * ");
            }
            System.out.println();
        }
    
        for(int i = n-1 ; i>=1 ; i--){
            for(int j = 1 ; j<=i ; j++){
                System.out.print(" * ");
            }
            System.out.println();
        }
        
}
}
