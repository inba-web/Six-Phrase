package OOPS.INHERITANCE.SINGLE;

public class Main {
    public static void main(String[] args) {
        Kitchen m = new Kitchen("Bowl");
        m.showVessel();  // inherited from House
        m.cook();        // method from Kitchen
    }
}
