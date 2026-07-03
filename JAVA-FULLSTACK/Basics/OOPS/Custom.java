package OOPS;

class custom extends Exception {
    custom(String msg) {
        super(msg);
    }  
    custom() { }
}

public class Custom extends Exception {
    public static void validate(int age) throws custom{
        if (age < 18) {
            throw new custom("Idhu Oru Exception");
            throw new custom();
        }
        System.out.println("valid");
    }

    public static void main(String[] args) throws custom {
        int age = 18;

        try {
            validate(age);
        } catch (Exception e) {
            if (e.getMessage() != null) {
                System.out.println(e.getMessage());
            } else {
                System.out.println("Message illa");
            }
        } finally {
            System.out.println("Meendu Varuga");
        }
    }
}
