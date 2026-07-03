// package PROBLEMS;

// public class math {

//     public static void main(String[] args) {
//         int count = 0;
//         for(int i = 1 ; i<=1000 ; i++){
//             if(i % 7 == 0 || i % 11 == 0){
//                 System.out.println(i);
//                 count+=1;
//             }
//         }
//         System.out.println(count);
//     }
// }


package PROBLEMS;

public class math {

    public static void main(String[] args) {
        int count = 0;
        for(int i = 1 ; i<=100 ; i++){
            if(i%5 != 0 && i%7 != 0){
                count+=1;
                // System.out.println(i);
            }
        }
        System.out.println(count);
    }
}