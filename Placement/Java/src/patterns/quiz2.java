package src.patterns;
import java.util.Scanner;
public class quiz2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Any Number :");
        int n = input.nextInt();

        for(int i = 1 ; i<=n ; i++){
            for(int j = 1 ; j<=n ; j++){
                if(i == (n+1)/2 || j == (n+1)/2 ){
                    System.out.print("1 ");
                }
                else{
                    System.out.print("0 ");
                }

            }
            System.out.println();
        }
    }
}
