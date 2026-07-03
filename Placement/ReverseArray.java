public class ReverseArray {

    public static void main(String[] args) {

        int arr[] = { 1, 2, 3, 4, 5 };
        int p1 = 0, p2 = arr.length - 1;
        for (int i = 0; i < arr.length / 2; i++) {
            int p3 = arr[i];
            arr[p1] = arr[p2];
            arr[p2] = p3;
            p1++;
            p2--;
        }

        for(int num : arr){
            System.out.print(num+" ");
        }
    } 
}