package PROBLEMS;
import java.util.*;

public class Bit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Any Number :");
        int number = input.nextInt();

        if(number % 2 == 0 ){
            number = number ^ (number>>1); 
        }else{
            number = (number & (~(1<<1))) + 3;
        }

        if(number % 4 == 0){
            number = number*2;
        }else if(number % 3 == 0){   
            number = number+7;
        }else{
            number = number-1;
        }

        System.out.println(number);

    }
}
