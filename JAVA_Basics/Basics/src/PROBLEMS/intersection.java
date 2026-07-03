package PROBLEMS;

import java.util.HashSet;

public class intersection {

    public static void main(String[] args) {

        HashSet<Integer> seen = new HashSet<Integer>();
        int a[] = {1,2,2,1}, b[] = {2,2,1,3};
        for(int i = 0 ; i<a.length ; i++){ 
            for(int j = 0 ; j<a.length ; j+=1){
                if(a[i] == b[j]){
                    seen.add(a[i]);
                }
            }
        }
        System.out.println(seen);
    }
}