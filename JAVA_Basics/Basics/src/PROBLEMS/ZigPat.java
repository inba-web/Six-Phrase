package PROBLEMS;

public class ZigPat {
    public static void main(String[] args) {
        String str = "PATRCICKNAM";
        int n=str.length();
        int k = 3;
        // int[][] res = new int[n][str.length()];  
        
        for(int i = 0 ; i<n ; i++){
            System.out.println(str.charAt(i));
        }
            for(int j = 1 ; j<n ; j++){
                System.out.println(str.charAt(j));
            }
            for(int j = 2 ; j<n ; j++){
                System.out.println(str.charAt(j));
            } 
    }
}
