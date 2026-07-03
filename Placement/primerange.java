// To find prime numbers range from one
import java.util.*;
public class primerange {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Starting Range : ");
        int a = input.nextInt();

        System.out.print("Enter Ending Range :");
        int b = input.nextInt();

        // This loop is start from "a" and end with "b"
        System.out.print("Prime Numbers From " + a + " to " + b + " Is : ");
        for(int i = a ; i<=b ; i++){
            if(prime(i)){
                System.out.print(i+" ");
            }
        }

    }

    // This Method is used for detecting prime numbers 
    // It return boolean value
        public static boolean prime(int n){
            if(n<=1){
                return false; 
            }

            int count = 0;

            for(int i = 1 ; i<=n ; i++){
                if(n%i == 0){
                    count+=1;
                }
            }

            if(count == 2){
                return true;
            }
            else{
                return false;
            }
        }
    }

