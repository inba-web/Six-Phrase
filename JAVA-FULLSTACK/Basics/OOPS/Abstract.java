package OOPS;

abstract class Java {
    void dataType() {
        System.out.println("Data Type");
    }

    abstract void operator();

}

class Ebook extends Java {
    void operator() {
        System.out.println("Operator from Ebook");
    }
}

class Podcast extends Java {
    void operator() {
        System.out.println("Operator from Podcast");
    }
}

public class Abstract {
    public static void main(String[] args) {
        Ebook ebk = new Ebook();
        Podcast pod = new Podcast();
        ebk.operator();
        pod.operator();
    }

}