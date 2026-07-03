package OOPS;

import java.util.ArrayList;
import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Queue;

public class Threads extends Thread {
    public static void main(String[] args) throws InterruptedException {
        // List<Integer> list = Collections.synchronizedList(new ArrayList<>());
        Queue<Integer> q = new PriorityQueue<Integer>((a,b) -> b-a);
        // q.add(5);
        // q.add(4);
        // q.add(0);
        // q.add(3);
        // q.add(1);

        q.offer(5); 
        q.offer(4);
        q.offer(0);
        q.offer(3);  
        q.offer(1);

        

        System.out.println(q);

    }
}
