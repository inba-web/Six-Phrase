import java.util.*;
public class reverse {
    public static void main(String[] args) {
        
    Scanner input = new Scanner(System.in);
    System.out.print("Enter Any Number :");
    int n = input.nextInt();
    int rev=0;
    while(n!=0){
        rev = rev*10+(n%10);
        n/=10;
    }
    System.out.print("Reversed Number :");
    System.out.println(rev);
    }
}
