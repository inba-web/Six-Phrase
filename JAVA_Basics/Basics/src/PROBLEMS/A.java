package PROBLEMS;
class A {
    static int count = 0;

    public A(){
        count+=1;
    }

    public static void main(String[] args) {
        A obj1 = new A();
        A obj2 = new A();
        A obj3 = new A();
        A obj4 = new A();

        System.out.println("Total Object Count : "+A.count);
    }
}