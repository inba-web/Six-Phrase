package PROBLEMS;

public class Practice {
    public static int rec(int n){
        if(n<5) return 0;
        System.out.println(n);
        return rec(n++);
    }
    public static void main(String[] args) {
        rec(5);
    } 
}
