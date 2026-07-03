// " ZOHO " Interview Question
package PROBLEMS;

public class SnakePattern {

    public static void main(String[] args) {
        int a[][] = {{10, 20, 30, 40},
                     {50, 60, 70, 80},
                     {90, 100, 110, 120}};

        for (int i = 0; i < a.length; i++) {
            if (i % 2 == 0) {
                // Left to Right for even rows (asusal)
                for (int j = 0; j < a[i].length; j++) {
                    System.out.print(a[i][j] + " ");
                }
            } else {
                // Right to Left for odd rows
                for (int j = a[i].length - 1; j >= 0; j--) {
                    System.out.print(a[i][j] + " ");
                }
            }
            System.out.println(); // Move to the next line after each row
        }
    }
}
