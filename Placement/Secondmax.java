public class SecondMax {

    public static void main(String[] args) {
        int[] arr = {1, 11, 2, 3, 40}; // Input array

        if (arr.length < 2) {
            System.out.println("Array must have at least two elements.");
            return;
        }

        int max = Integer.MIN_VALUE;      
        int secondMax = Integer.MIN_VALUE; 

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];   
            } else if (arr[i] > secondMax && arr[i] != max) {
                secondMax = arr[i];     
            }
        }

        if (secondMax = = Integer.MIN_VALUE) {
            System.out.println("No second maximum found (all elements are the same).");
        } else {
            System.out.println("The second maximum value is: " + secondMax);
        }
    }
}
