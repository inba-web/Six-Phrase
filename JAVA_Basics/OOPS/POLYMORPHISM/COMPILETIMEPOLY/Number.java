package OOPS.POLYMORPHISM.COMPILETIMEPOLY;

public class Number {

    void show(int n){
        System.out.println(n);
    }

    void show(int x, String c){
        System.out.println(c + " " + x);
    }

    int show(int x , int y){
        System.out.println(x + y);
        return x+y;
    }
    
}