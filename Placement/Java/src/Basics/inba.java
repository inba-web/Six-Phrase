public class inba {
    public static void main(String[] args) {
        int a = 5, b = 6,c = a/b , d = a%b;
       /*
        ---------------
       // Printing values
        System.out.println(c);
        System.out.println(d);
        ---------------

        // Logical Operator
        boolean result = a>b;
        System.out.println(result);


        boolean result1 = a<b;
        System.out.println(result1);
         

        // Ternary Operator
         c = (!(b==a))&&((a<b)||(55!=56))? 5-b: b-a;
         System.out.println(c);

        

        int p1 = 20;
        int p2 = 18;

        String resultp1;
        String resultp2;

        resultp1 = (p1>=21)? "Accepted" : "Rejected";
        resultp2 = (p2>=21)? "Accepted" : "Rejected";

        System.out.println(resultp1);
        System.out.println(resultp2);
        */

        c = (a<b) ? b : a; // a = 5 b = 6
        System.out.println("Greatest is : " + c);
    }
}
