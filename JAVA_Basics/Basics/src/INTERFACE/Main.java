package INTERFACE;

interface Animal {
    void makeSound();  
}

// interface  Main1 extends Animal{  

// }
class Dog implements Animal {
    public void makeSound() {          
        System.out.println("Dog says: Woof!");
    }
} 

class Cat implements Animal {
    public void makeSound() {
        System.out.println("Cat says: Meow!");
    }
}

public class Main {
    public static void main(String[] args) {
        Animal myDog = new Dog();  // Animal interface reference, Dog object
        Animal myCat = new Cat();  // Animal interface reference, Cat object

        myDog.makeSound();  // Output: Dog says: Woof!
        myCat.makeSound();  // Output: Cat says: Meow!
    }
}
