package PROBLEMS;
import java.util.*;
public class basic {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Any Number :");
        int n = input.nextInt();
        for(int i = 'a' ; i<='z' ; i++){
            System.out.println((char)i);
        }
        
        System.out.println();
        for(int i = 'a' ; i<='z' ; i++){
            System.out.println((int)i);
        }
        int k = 99;
        System.out.println((char)k);
        char a = 'Z';
        System.out.println((int)a);

        int z = '1';
        System.out.println((int)z);

        for(int i = '0' ; i<='9' ; i++){
            System.out.println((char)i+" -> "+i);
        }
    }
}
