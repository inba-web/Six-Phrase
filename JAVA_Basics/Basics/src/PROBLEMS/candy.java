
package PROBLEMS;

public class candy {

    public static void main(String[] args) {
        int arr[] = {5,10,4,12,3};      
    
        int count = arr.length;
        for(int i = 0 ; i<arr.length -1 ; i++){
            if(i != 0 && i != arr.length){
                if(arr[i] > arr[i-1]){
                    count+=1;
                }

                if(arr[i] > arr[i+1]){
                    count+=1;
                }
             }
        } 
        
        System.out.println("Number Of Candies : "+count);

}
}