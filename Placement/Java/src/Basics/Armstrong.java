import src.Basics.*;
public class Armstrong {
    public static void main(String[] args) {
        int n = 153; 
        int r = n;   
        int sum = 0;

        while (n > 0) {
            int mod = n % 10;    
            sum = sum+ mod * mod * mod;
            n /= 10;             
        }

        if (r == sum) {
            System.out.println(r + " is an Armstrong Number");
        } else {
            System.out.println(r + " is Not an Armstrong Number");
        }
    }
}
