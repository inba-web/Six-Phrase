package PROBLEMS;
import java.util.*;
public class table {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Table Number :");
        int table = input.nextInt();
        System.out.print("Enter Table Rows :");
        int row = input.nextInt();

        for(int i = 1 ; i<=row ; i++){
            System.out.println(i+" * "+table+ " = " + (i*table));
        }
    }
}