package Collections;

import java.util.*;

public class list {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();
        // input.nextLine();
        ArrayList<String> list = new ArrayList<>();
        for(int i = 0 ; i<n ; i++){
            String str = input.nextLine();
            list.add(str);
        }

        System.out.println(list);
    }
    
}