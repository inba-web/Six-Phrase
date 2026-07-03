package PROBLEMS;
import java.util.*;
public class FristNonRepeating {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Size Of The Array :");      
        int s = input.nextInt();
        int[] arr = new int[s];
        
        for(int i = 0 ; i<arr.length ; i++){  
            arr[i] = input.nextInt(); 
        }

        int ptr = 0;
            for(int i = 0 ; i<s ; i++){
                if(ptr != i){
                    if(arr[ptr] == arr[i]){                    
                        ptr++;                     
                        i = 0;
                    } 
                    if(i == arr.length-1){
                        System.out.println("First Non-repeating : "+arr[ptr]);
                        break;
                    }else{
                        System.out.println("There is no non-repeating numbers");
                        break;
                    }
                }
            }
    }
}