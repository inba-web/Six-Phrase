package PROBLEMS;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class leaderelment {

    public static void main(String[] args) {
        List<Integer> leaders = new ArrayList<>();

        int[] arr = {16,17,4,3,5,2};
        int maxRight = arr[arr.length -1];
        leaders.add(maxRight);

        for(int i = arr.length-2 ; i>=0 ; i--){
            if(arr[i] > maxRight){
                maxRight = arr[i];
                leaders.add(maxRight);
            }
        }

        Collections.reverse(leaders);
        // Collections.reverse(leaders);

        System.out.println("Leader Elements :"+leaders);
    }
}