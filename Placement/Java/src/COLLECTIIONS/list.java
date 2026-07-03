package src.COLLECTIIONS;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Stack;
import java.util.Vector;

public class list {
    public static void main(String[] args) {
        // Array List
        ArrayList<Integer> list = new ArrayList<Integer>();
        list.add(10);
        list.add(20);
        list.add(30);

        System.out.println("Array List :"+list);

        // Linked List
        LinkedList<Integer> linked = new LinkedList<Integer>();
        linked.add(60);
        linked.add(50);
        linked.add(40);

        System.out.println("Linked List :"+linked);

        Vector<Integer> vect = new Vector<Integer>();
        vect.add(70);
        vect.add(80);
        vect.add(90);
        System.out.println("Vector : "+vect);
    

    Stack<Integer> stak = new Stack<Integer>();
    stak.push(100);
    stak.push(110);
    stak.push(120);
    System.out.println("Stack Elements : "+stak);

    }
}