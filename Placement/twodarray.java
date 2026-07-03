import java.util.Scanner;
public class twodarray {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Enter The Row Size : ");
        int row = input.nextInt();

        System.out.print("Enter The Column Size : ");
        int col = input.nextInt();

        int two[] [] = new int[row][col];

        for(int i = 0 ; i<row ; i++){
            for(int j = 0 ; j<col ; j++){
                System.out.print("Enter The Array Element For " + (i+1) + " " + (j+1) + " :");
                two[i][j] = input.nextInt();
            }
        }

        System.out.println("Give Array Is :");
        for(int i = 0 ; i<row ; i++){
            for(int j = 0 ; j<col ; j++){
                System.out.print(two[i][j]+" ");
            }
            System.out.println();
        }

    }
}
