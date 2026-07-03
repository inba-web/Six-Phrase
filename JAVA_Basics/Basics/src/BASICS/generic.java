public class generic {
    static <T>void display(T a){
        System.out.println(a);
    }

    public static void main(String[] args) {
        display(5);
        display("Rsmart");
        display(true);
    }
}