import java.util.Scanner;
public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long num = scanner.nextLong();
        int count = numberOfDigits(num);
        System.out.println(count);
    }
    public static int numberOfDigits(long num) {
       
          // Enter your code here.... 
      int digit = 0;
      
      while(num!=0){
        long mod = num%10;
        digit+=1;
        num/=10;
      }
      
      return digit;
    }
}