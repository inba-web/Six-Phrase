import java.util.Scanner;
public class pair {
  public static void main(String[]args){
    Scanner input = new Scanner(System.in);
    int n = input.nextInt();
    
    for(int i = 1 ; i*i<=n ; i++){
        if(n%i == 0){
          System.out.println(i+" * "+n/i);
        }
    }
    
  }
}

