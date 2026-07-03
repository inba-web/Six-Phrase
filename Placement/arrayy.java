import java.util.Scanner;
public class arrayy {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter The Size Of The Array : ");
        int s = input.nextInt();

        int a[] = new int[s];

        for(int i = 0 ; i<s ; i++){
            System.out.print("Enter The Element For " + (i+1) + " :");
            a[i] = input.nextInt();
        }

        input.close();
        
        System.out.print("Given Array Is :");
        for(int i = s-1 ; i>=0 ; i--){
            System.out.print(a[i]+" ");
        }
    }
}