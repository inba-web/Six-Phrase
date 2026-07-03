package PROBLEMS;

public class RepeatStr {
    public static void main(String[] args) {
        String str ="fcodhobst";

        int ptr = 0;        
        int ptr2 = str.length()-1;

        while(str.charAt(ptr) != str.charAt(ptr2)){
            ptr2--; 
            if(ptr == ptr2){
                ptr++;
                ptr2 = str.length()-1;
            } 
        }
        System.out.println(str.charAt(ptr));
    
    }
}
