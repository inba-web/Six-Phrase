package PROBLEMS;

public class Kaeprekar {

    public static boolean Kap(int n) {
        long sq = (long) n * n; 
        long temp = sq;
        int len = 0;

        while (temp != 0) {
            len++;
            temp /= 10;
        }

        long mod = sq % (long) Math.pow(10, (len + 1) / 2);
        long div = sq / (long) Math.pow(10, (len + 1) / 2);

        return (mod + div) == n;
    }

    public static void main(String[] args) {
        if (Kap(45)) System.out.println("true");
        else System.out.println("false");
    }
}
