package OOPS.POLYMORPHISM.POLY;

public class Main {
    public static void main(String[] args) {
        Animal obj1 = new Animal();
        Elephant obj2 = new Elephant();
        Tiger obj3 = new Tiger();

        obj2.makeSound();
        obj1.makeSound();
        obj3.makeSound();
    }
}