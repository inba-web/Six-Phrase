import java.util.Scanner;
public class harshed {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Any Number :");
        int n = input.nextInt();
        int sum = 0,real=n;

        while(n!=0){
            sum = sum+(n%10);
            n/=10;
        }

        int mod = real%sum;
        
        if(mod == 0){
            System.out.println(real+" is harshed number");
        }

        else{
            System.out.println(real+" is not a harshed number");
        }
    }
}
