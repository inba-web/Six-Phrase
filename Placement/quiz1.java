import java.util.Scanner;
public class quiz1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int count=0;
        
        for(int i = 1 ; i<=n ; i++){
            for(int j = i ; j<=(i+i)-1 ; j++){
                if(n==count)
                    break;
                    System.out.print(i+" ");
                    count+=1;
            }
        }
    }
}
