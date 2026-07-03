package OOPS.POLYMORPHISM.POLY;

class Animal {
    public void makeSound() {
        System.out.println("Animal Sound");
    }
}

class Elephant extends Animal {
    @Override
    public void makeSound() {  
        System.out.println("Elephant Sound");
    }
}

class Tiger extends Animal {
    @Override
    public void makeSound() {             
        System.out.println("Tiger Sound");
    }
}

public class Poly {
    public static void main(String[] args) {
        Animal a1 = new Elephant();
        Animal a2 = new Tiger();
        Animal a3 = new Animal();

        a1.makeSound();  
        a2.makeSound();  
        a3.makeSound();  
    }
}
