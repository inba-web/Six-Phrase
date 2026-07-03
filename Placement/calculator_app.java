import java.util.Scanner;
public class calculator_app {
    // Addition Function
    public int add(int num1,int num2) {
        int ans = num1+num2;
        return ans;
    }

    // Subtraction Function
    public int sub(int num1,int num2){
        int subtraction = num1-num2;
        return subtraction;
    }

    // Multiplication Function
    public int mul(int num1,int num2){
        int multiplication = num1*num2;
        return multiplication;
    }

    // Division Function
    public int div(int num1,int num2){
        int division = num1/num2;
        return division;
    }

    public static void main(String[] args){
        calculator_app obj = new calculator_app();
        Scanner inputs = new Scanner(System.in);
        System.out.print("Enter Number 1 : ");
        int a = inputs.nextInt();
        System.out.print("Enter Number 2 : ");
        int b = inputs.nextInt();

        System.out.println("-------------Sum Of " + a + " and " + b + " is :" + obj.add(a,b)+"-----------");
        System.out.println("Difference Of " + a + " and " + b + " is :" + obj.sub(a,b));
        System.out.println("Product Of " + a + " and " + b + " is :" + obj.mul(a,b));
        System.out.println("Division Of " + a + " and " + b + " is :" + obj.div(a,b));
    } 
}
