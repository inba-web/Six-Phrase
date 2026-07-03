import java.util.*;

public class Intersection {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Size For A :");
        int a = input.nextInt();
        System.out.print("Enter Size for B :");
        int b = input.nextInt();

        int arr1[] = new int[a]; 
        int arr2[] = new int[b];

        for(int i = 0 ; i<a ; i++){
            System.out.print("Enter Element For Pos " + (i+1) + " : ");
            arr1[i] = input.nextInt();
        }

        for(int i = 0 ; i<b ; i++){
            System.out.print("Enter Element For Pos " + (i+1) + " : ");
            arr2[i] = input.nextInt();  
        }

        HashSet<Integer> sol = new HashSet<>();

        for(int i = 0 ; i<a ; i++){
            for(int j = 0 ; j<b ; j++){
                if(arr1[i] == arr2[j]){
                    sol.add(arr2[j]); 
                }
            }
        }

        System.out.println("InterSection Of The Two Arrays : ");
        for(int i : sol){
            System.out.print(i+" ");
        }
    }
}
