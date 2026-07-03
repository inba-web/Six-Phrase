package PROBLEMS;

public class Static {

    public static class A{
        static int a;
        int b;  
        public static String hello(){
            return "hello";
        }
    }

    public static class B{
        int x; 
        int y;
    }

    public static void main(String[] args) {
        // A obj = new A();
        System.out.println(A.hello());
        // B obj2 = new B();
        // B b = new B();
        // obj.a = 10;
        // System.out.println(A.a);
        // obj.b = 20;
        // System.out.println(obj.b);      

        // obj2.x = 100;
        // obj2.y = 200;

        // System.out.println(obj2.x);
        // System.out.println(obj2.y);  
        // System.out.println(b.x+" "+b.y);

    }

}