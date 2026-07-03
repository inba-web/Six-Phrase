public class generic2 {
    static <T>void display(T[] val){
        for(T i:val){
            System.out.print(i);
        }
    }
    public static void main(String[] args) {
        Integer[] arr = {1,2,3,4,5};
        display(arr);
        String[] arr2 = {"Rsmart","Java","Python"};
        display(arr2);
        Double[] arr3 = {1.1,2.2,3.3,4.4};
        display(arr3 );
    }
}
