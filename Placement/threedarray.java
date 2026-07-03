import java.util.Scanner;
public class threedarray {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Declaring a 3D array with sizes
        int[][][] arr = new int[2][2][2];

        // Input elements
        System.out.println("Enter 8 elements for the 3D array:");
        for (int i = 0; i < 2; i++) {        // Loop through blocks
            for (int j = 0; j < 2; j++) {    // Loop through rows
                for (int k = 0; k < 2; k++) { // Loop through columns
                    System.out.printf("Enter element at arr[%d][%d][%d]: ", i, j, k);
                    arr[i][j][k] = sc.nextInt();
                }
            }
        }

        // Display the elements
        System.out.println("\nThe 3D array is:");
        for (int i = 0; i < 2; i++) {
            System.out.println("Block " + i + ":");
            for (int j = 0; j < 2; j++) {
                for (int k = 0; k < 2; k++) {
                    System.out.print(arr[i][j][k] + " ");
                }
                System.out.println(); // Move to the next row
            }
            System.out.println(); // Move to the next block
        }
    }
}


