package Collections;
import java.util.*;

public class Swap {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int a, b;
        System.out.println("Enter Number 1:"); // 10
        a = input.nextInt();
        System.out.println("Enter Number 2:"); // 20
        b = input.nextInt();

        // Swapping without temp  a = 10 b = 20
        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println("After Swapping:");

        System.out.println("a = " + a + ", b = " + b);
    }
}