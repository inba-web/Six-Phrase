public class Method {
    public static int addNum(int a,int b){
        return a+b;
    }
    public static void main(String[] args) {
        int result = addNum(10, 10);
        char resultc = check('z');
        System.out.println(result);
        System.out.println("Value :"+resultc);
    }

    public static char check(char z){
        if(z == 'z' || z == 'a'){
            return 'c';
        }
        return 'w';
    }
}
