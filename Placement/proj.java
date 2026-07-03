import java.util.Scanner;
public class proj {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int Result = 0;
        // Question-1

        System.out.println("Start with A :");

        System.out.println("Option 1 : Asset");
        System.out.println("Option 2 : Zebra");
        System.out.println("Option 3 : Yellow");
        System.out.println("Option 4 : Yatch");

        System.out.print("Enter Your Answer :");
        String ans_1 = input.nextLine();

        // Question - 2
        System.out.println("Start with B :");

        System.out.println("Option 1 : Asset");
        System.out.println("Option 2 : Zebra");
        System.out.println("Option 3 : Business");
        System.out.println("Option 4 : Yatch");

        System.out.print("Enter Your Answer :");
        String ans_2 = input.nextLine();

        // Question - 3
        System.out.println("Start with C :");

        System.out.println("Option 1 : Asset");
        System.out.println("Option 2 : Commitment");
        System.out.println("Option 3 : Yellow");
        System.out.println("Option 4 : Yatch");

        System.out.print("Enter Your Answer :");
        String ans_3 = input.nextLine();

        // Question - 4

        System.out.println("Start with D :");

        System.out.println("Option 1 : Asset");
        System.out.println("Option 2 : Deployment");
        System.out.println("Option 3 : Yellow");
        System.out.println("Option 4 : Yatch");

        System.out.print("Enter Your Answer :");
        String ans_4 = input.nextLine();

        String arr[] = {ans_1,ans_2,ans_3,ans_4};
        String ans[] = {"Asset","Business","Commitment","Deployment"};
        
        for(int i = 0 ; i<4 ; i++){
            System.out.println(arr[i]);
        }
          
        
           if(arr[0] == ans[0]){
            System.out.println("1 Correct");
           }
           else{
            System.out.println("1 Wrong");
           }

           if(arr[1] == ans[1]){
            System.out.println("2 Correct");
           }
           else{
            System.out.println("2 Wrong");
           }

           if(arr[2] == ans[2]){
            System.out.println("3 Correct");
           }
           else{
            System.out.println("3 Wrong");
           }

           if(arr[3] == ans[3]){
            System.out.println("4 Correct");
           }
           else{
            System.out.println("4 Wrong");
           }

        

    }
}
