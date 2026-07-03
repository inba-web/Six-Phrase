package OOPS.INHERITANCE.SINGLE;

// Kitchen extends House (inheritance)
public class Kitchen extends House {
    public Kitchen(String n) {
        super(n); // call parent constructor with string
    }

    public void cook() {
        System.out.println("Cooking with " + vessel);
    }
}
