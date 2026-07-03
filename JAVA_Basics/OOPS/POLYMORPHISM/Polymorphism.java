// Compile time Polymorphism

// public class Polymorphism {
//         int Poly(int a, int b){
//             return a+b;
//         }

//         float Poly(int a, int b,float c){
//             return a+b-c;
//         }
//     public static void main(String[] args) {
//         Polymorphism obj = new Polymorphism();
//         System.out.println(obj.Poly(10, 10));
//         System.out.println(obj.Poly(10, 20, 10));
//     }
// }

// Runtime Polymorphism

public class Polymorphism {

    static class Animal {
        void makeSound() {
            System.out.println("Animal makes Sound");
        }
    }

    static class Dog extends Animal {

        void makeSound() {
            System.out.println(" Dog is Barking ");
        }
    }

    static class Cat extends Dog {
        void makeSound() {
            System.out.println(" Cat ");
        }
    }

    static class Parrot extends Cat {
        void makeSount() {
            System.out.println(" Parrot ");
        }
    }

    public static void main(String[] args) {
        
    }

}