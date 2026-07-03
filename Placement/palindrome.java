import java.util.Scanner;
public class palindrome {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Any Number :");
        int n = input.nextInt();
        int rev = 0;
        int palindrome = n;
        
        while(n!=0){
            rev=rev*10+(n%10);
            n/=10;
        }

        if(rev == palindrome){
            System.out.println(palindrome+" is a palindrom number");
        }
        else{
            System.out.println(palindrome+" is not a palindrome number");
        }
    }
}
