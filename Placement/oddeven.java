import java.util.*;
public class oddeven {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Any Number :");
        int n = input.nextInt();
        int oc = 0, ec = 0;
        while(n!=0){
            int last_digit = n%10;
            if(last_digit%2 == 0){
                ec+=1;
            }

            else{
                oc+=1;
            }
            
            n/=10;
        }
        System.out.println("Odd Count : "+oc);
        System.out.println("Even Count : "+ec);

    }
}
