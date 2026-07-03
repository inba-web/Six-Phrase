import java.util.*;
public class string {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Any String :");
        String a = input.nextLine();
        int len = a.length();
        System.out.print("Reversed String :");
        for(int i = len-1 ; i>=0 ; i--){
            System.out.print(a.charAt(i));
        }
    }
}
