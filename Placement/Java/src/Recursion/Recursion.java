package src.Recursion;
import java.util.Scanner;
public class recursion {
    public static int sam(int x){
        if(x==1){
            return 1;
        }
        else{
            return 1+sam(x);
        }
    }
    public static void main(String[] args) {
        Scanner src = new Scanner(System.in);
        int x = src.nextInt();
        int result = sam(x);
        System.out.println(result);
    }
}
