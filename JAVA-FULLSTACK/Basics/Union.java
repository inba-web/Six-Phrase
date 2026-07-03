import java.util.*;

public class Union {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter The Size for A :");
        int a = input.nextInt();
        System.out.println("Enter The Size for B :");
        int b = input.nextInt();

        int arr1[] = new int[a];
        int arr2[] = new int[b];

        for (int i = 0; i < a; i++) {
            arr1[i] = input.nextInt();
        }

        for (int i = 0; i < b; i++) {
            arr2[i] = input.nextInt();
        }

        Set<Integer> unionSet = new HashSet<>();

        for (int i = 0; i < a; i++) {
            unionSet.add(arr1[i]);
        }

        for (int i = 0; i < b; i++) {
            unionSet.add(arr2[i]);
        }

        System.out.println("Union of both arrays:");
        for (int val : unionSet) {
            System.out.print(val + " ");
        }

    }
}
