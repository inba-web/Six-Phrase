package OOPS;

interface Java {
    abstract void dataType();
    abstract void operator();
    static void identifiers(){
        System.out.println("This is identifier in interface as static");
    }
    default void greet(){
        System.out.println("From Interface");
    }
}

class Ebook implements Java {
    public void operator() {
        System.out.println("This is Operator from EBokk");
    }
    public void dataType(){
        System.out.println("This is Datatype from EBook");
    }
}

class Podcast implements Java {
    public void operator() {
        System.out.println("This is Operator from Podcast");
    }
    public void dataType(){
        System.out.println("This is a Data Type from Podcast");
    }
}

public class InterfaceExample {
    public static void main(String[] args) {
        Java ebk = new Ebook();
        Java pod = new Podcast();
        ebk.dataType();
        ebk.operator();
        pod.dataType();
        pod.operator();
        Java.identifiers();
        ebk.greet();
        pod.greet();
    }
}
