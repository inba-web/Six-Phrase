// sum of proper factor is equal to given no is perfect no
// less than given no defficeint no
// greater than gn no abundant no
import java.util.Scanner;
public class perfect{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Any Number :");
        int n = input.nextInt();
        int sum = 0;
        
        for(int i = 1 ; i<n ; i++){
            if(n%i == 0 ){
                sum+=i;
            }
        }
        System.out.println(sum);

        if(sum == n){
            System.out.println("Perfect Number");
        }
        
        else if(sum<n){
            System.out.println("Defficeint Number ");
        }

        else{
            System.out.println("Abundant Number ");
        }
    }
}
