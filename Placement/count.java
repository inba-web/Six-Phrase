import java.util.*;
public class count {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();
        int count = 0,mod;

        while(n!=0){
            mod = n%10;
            count+=1;
            n/=10;
        }
        System.out.println(count);
    }
}
