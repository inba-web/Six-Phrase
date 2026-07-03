import java.util.Scanner;
public class inba{
public static void main(String[] args){
    Scanner obj = new Scanner(System.in);
    int N,prod = 1;
     N = obj.nextInt();

    int arr[]=new int[N];

    for(int i = 0 ; i<N ; i++){
        arr[i] = obj.nextInt();
    }

    for(int i = 0 ; i<N ; i++){
        prod = prod*arr[i];
    }

    System.out.print(prod);
}

}