package OOPS;

class Java{
    public void mthod1(){
        System.out.println("Public Method in Java Class");
    }


    private void mthod2(){
        System.out.println("Private method in Java Class");
    }

    protected void mthod3(){
        System.out.println("Protected method in java class");
    }

    void mthod4(){
        System.out.println("Default Method in Java Class");
    }

    void getPrivate(){                     
        mthod2();
        System.out.println("Through Getter"); 
    }
}

public class Encapsulation {
    public static void main(String[] args) {
        
        Java obj = new Java();
        obj.mthod1();
    }
}
