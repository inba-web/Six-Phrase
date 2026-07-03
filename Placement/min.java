// second minimum element in the array
public class min {
    public static void main(String[] args) {
        int arr[] = {10,20,30,40,50,5};
        int min = 0;
        // int s_min = arr[0];
        for(int i = 0 ; i<arr.length ; i++){
            if(arr[min]<arr[i+1]){ // 10
                min = arr[i];
            }
        }

        // for(int i = 0 ; i<arr.length ; i++){
        //     if(min<s_min && arr[i]<s_min){
        //         s_min = arr[i];
        //     }
        // }

        System.out.println(" Second Minimum :"+min);
    }
}
