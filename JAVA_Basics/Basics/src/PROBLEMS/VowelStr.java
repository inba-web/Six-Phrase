package PROBLEMS;

import java.util.*;
public class VowelStr {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
    
        System.out.print("Enter Any String : ");
        String strn = input.nextLine(); // whasington
        String str = strn.toLowerCase();

        int f = 0,b = str.length()-1;

        for(int i = 0 ; i<b ; i++){
            char ch = str.charAt(i);
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                f = i;
                break;
            }
        }

        for(int i = b ; i>=0 ; i--){
            char ch = str.charAt(i);
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                b = i;
                break;
            }
        }

        String res = "";

        for(int i = f ; i<=b ; i++){
            res += str.charAt(i);
        }

        System.out.println(res); 
    }
}