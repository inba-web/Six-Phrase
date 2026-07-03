import java.util.Scanner;
public class input {

    public static void main(String[] args) {
        Scanner inba = new Scanner(System.in);

        int a,b,c;
        System.out.println("Enter the first number:");
        a = inba.nextInt();

        System.out.println("Enter the second number:");
        b = inba.nextInt();

        System.out.println("Enter the third number:");
        c = inba.nextInt();

        System.out.println("add"+ (a+b+c));
    }
}