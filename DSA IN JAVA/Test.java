import java.util.*;

public class Test {

    public static boolean squareFree(int n){
        int i; 
        for(i = 2 ; i*i<=n ; i++){
            if(n % (i*i) == 0) {
                System.out.println(i*i);
                return false;
            }
        }
        System.out.println(i*i);
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Any Number : ");
        int n = input.nextInt();
        boolean ans = squareFree(n);
        System.out.println(ans == true ? "Yes" : "No");
        // if(15% 9 == 0) System.out.println("yes");
        // else System.out.println("no");
    }
}
