package OOPS;
import java.util.*;

public class Form{
    static String name;
    static int age;
    Form(String name, int age){ 
        this.name = name;
        this.age = age;
    }
}

public class Objects {
    static int a = 10;
    public static void main(String[] args) {    
        Form s1 = new Form();
        Form.name = "INBA";
        Form.age = 18;

        System.out.println(a);
        s1.name = "oierj";
        s1.age = 12;

        System.out.println(Form.name+" "+Form.age);  
        System.out.println(Form.name+" "+Form.age); 
    }
}
