import java.util.*;
public class UserInput {

    static class Node{
        int data;
        Node next;
        Node (int data){
            this.data = data;
            this.next = null;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 3 values :");
        Node node1 = new Node(sc.nextInt());
        Node node2 = new Node(sc.nextInt());
        Node node3 = new Node(sc.nextInt()); 

        node1.next = node2;
        node2.next = node3;
        node3.next = null;

        Node temp = node1;
        int i = 1;
        
        while(temp != null){
            System.out.println(" Node "+i+" data : "+temp.data);
            temp = temp.next;
            i++;
        }
    }
}