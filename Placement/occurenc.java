import java.util.Scanner;
public class occurenc {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Numbers :");
        int n = input.nextInt();
        int zc = 0, oc = 0;
        while(n!=0){
            int last_digit = n%10;

            if(last_digit == 0){
                zc+=1;
            }

            else if(last_digit == 1){
                oc+=1;
            }
            n/=10;
        }

        System.out.println("Zero Count :"+zc);
        System.out.println("One Count :"+oc);
    }
}
