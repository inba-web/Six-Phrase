import java.util.*;
public class amicable {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter Number 1 : ");
        int num1 = input.nextInt();

        System.out.print("Enter Number 2 :");
        int num2 = input.nextInt();

        int sum1 = 0,sum2 = 0;

        for(int i = 1 ; i<=num1/2 ; i++){
            if(num1%i==0){
                sum1+=i;
            }
        }

        for(int i = 1 ; i<=num2/2 ; i++){
            if(num2%i == 0){
                sum2+=i;
            }
        }

        if(sum1 == num2 && sum2 == num1){
            System.out.print(num1+" and " + num2 + " are amicable numbers." );
        }

        else{
            System.out.print(num1 + " and " + num2 + " are not amicable numbers.");
        }
    }
}
