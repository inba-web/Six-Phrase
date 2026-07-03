import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter The Size of The Array : ");
        int n = input.nextInt();
        int a[] = new int[n]; 
        
        for(int i = 0 ; i < n ; a[i++] = input.nextInt());
        
        System.out.println("Original Array:");
        for(int i = 0 ; i < n ; System.out.print(a[i++] + " "));
        System.out.println();

        for(int i = 0 ; i < n - 1 ; i += 2){
            int temp = a[i];
            a[i] = a[i+1];  
            a[i+1] = temp;
        }

        System.out.println("Swap Adjacent Numbers:");
        for(int i = 0 ; i < n ; System.out.print(a[i++] + " "));
    }
}
