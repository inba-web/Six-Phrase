import java.util.Scanner;
public class maximum {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter The Size Of The Array : ");
        int s = input.nextInt();
        int a[] = new int [s];
        int max = a[0];
        int min = a[0];
        
        for(int i = 0 ; i<s ; i++){
            System.out.print("Enter The Array Element For " + (i+1) + " :");
            a[i] = input.nextInt();
        }

        

        System.out.println("Maximum Number is : " + max);
        System.out.println("Minimum Number is : " + min);

    }
}