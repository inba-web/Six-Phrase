public class least3 {
    public static void main(String[] args) {

        int num1 = 5, num2 = 2, num3 = 5;

        int least;
        if (num1 < num2 && num1 < num3) {
            least = num1;
        } else if (num2 < num3) {
            least = num2;
        } else {
            least = num3;
        }

        System.out.println("The least number is: " + least);
    }
}
