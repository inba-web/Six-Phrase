package PROBLEMS;

public class OneRotate {

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        int[] rotate = new int[arr.length];
        
        rotate[0] = arr[arr.length-1];

        for(int i = 1 ; i<arr.length ; i++){
            rotate[i] = arr[i-1];
        }

        System.out.println("Array Rotation : ");
        for(int i = 0 ; i<rotate.length ; i++){
            System.out.print(rotate[i]+" ");
        }System.out.println();
    } 
}