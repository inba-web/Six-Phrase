package src.patterns;
import java.util.Scanner;
public class quiz {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Any Number :");
        int n = input.nextInt();

            for(int i = n ; i>=0 ; i--){
            for(int j = 1 ; j<=i ; j++){
                if(i == j)
                    System.out.print(j+" ");
                else{
                    System.out.print("0 ");
                }
            }

            System.out.println();
        }
    }
}
