package src.patterns;
import java.util.Scanner;
public class Practice {
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Number :");
        int n = input.nextInt();  // n = 4

        // pattern - 1

        // for(int i = 1 ; i<=n ; i++){
        //     for(int j = 1 ; j<=n ; j++){
        //         if(i == 1 || j == 1 || i == n || j == n){
        //             System.out.print("* ");
        //         }
        //         else{
        //             System.out.print("  ");
        //         }
        //     }
        //     System.out.println();
        // }


        // patter - 2

        // for(int i = 1 ; i<=n ; i++){
        //     for(int k = 1 ; k<=(n-i)+1 ; k++){
        //         System.out.print(" ");
        //     }
        //     for(int j = 1 ; j<=i ; j++){
        //         System.out.print(i+" ");
        //     }
        //     System.out.println();
        // }

        // pattern - 3

    //     for(int i = 1 ; i<=n ; i++){
    //         for(int j = 1 ; j<=i ; j++){
    //             System.out.print(j+" ");
    //         }
    //         System.out.println();
    //     }

        
       // pattern - 4

    //    for(int i = n ; i>=0 ; i--){
    //     for(int j = 1 ; j<=i ; j++){
    //         System.out.print(j+" ");
    //     }
    //     System.out.println();
    //    }

    //   // pattern - 5

    //     int count = 0;
    //   for(int i = 1 ; i<=n ; i++){
    //     for(int j = 1 ; j<=i ; j++){
    //         count+=1;
    //         System.out.print(count+" ");
    //     }
    //     System.out.println();
    //   }

        // // pattern - 6

        // int count = 1;
        // for(int i = 1 ; i<=n ; i++){
        //     for(int j = 1 ; j<=i ; j++){
        //         System.out.print(count+" ");
        //         count = (count==0)? 1:0;            }
        //     System.out.println();
        // }

        // pattern - 7

        // for(int i = 1 ; i<=n ; i++){
        //     for(int j = 1 ; j<=(n-i) ; j++){
        //         System.out.print("  ");
        //     }

        //     for(int k = i ; k>=1 ; k--){
        //         System.out.print(k+" ");
        //     }

        //     for(int z = 2 ; z<=i ; z++){
        //         System.out.print(z+" ");
        //     }

        //     System.out.println();
        // }

        // pattern - 8

    //     for(int i = 1 ; i<=n ; i++){
    //         for(int k = 1 ; k<=i ; k++){
    //             System.out.print(" ");
    //         }

    //         for(int j = 1 ; j<=n ; j++){
    //             System.out.print("* ");
    //         }
    //         System.out.println();
    //     }
    // }


      // pattern - 9

    //   for(int i = 1 ; i<=n ; i++){
    //     for(int j = 1 ; j<=(n-i) ; j+=1){
    //         System.out.print(" ");
    //     }
        
    //     for(int k = 1 ; k<=i ; k++){
    //         System.out.print("* ");
    //     }

    //     System.out.println();
    //   }

    //   for(int i = 2 ; i<=n ; i++){
    //     for(int j = 1 ; j<=i-1 ; j++){
    //         System.out.print(" ");
    //     }

    //     for(int k = n ; k>=i ; k--){
    //         System.out.print("* ");
    //     }

    //     System.out.println();
    //   }


        // pattern - 10
            // first half
        for(int i = 1 ; i<=n ; i++){
            for(int j = 1 ; j<=i ; j++){
                System.out.print("* ");
            }

            for(int k = 1 ; k<=2*(n-i) ; k++){
                System.out.print("  ");
            }

            for(int z = 1 ; z<=i ; z++){
                System.out.print("* ");
            }

            System.out.println();
        }
      
        for(int i = n-1 ; i>0 ; i--){
            for(int j = 1 ; j<=i ; j++){
                System.out.print("* ");
            }

            for(int k = 1 ; k<=2*(n-i) ; k++){
                System.out.print("  ");
            }

            for(int z = 1 ; z<=i ; z++){
                System.out.print("* ");
            }

            System.out.println();
        }

}
}
