import java.util.*;
public class InsertAtEnd {

    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
            this.next = null;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Node head = null;
        Node tail = null;

        int count = 0;

        while(count < 3){
            Node newNode = new Node(input.nextInt());

            if(head == null){
                head = tail = newNode;
            } else { 
                tail.next = newNode;
                tail = newNode;
            }
            count += 1;
        }

        Node temp = head;

        System.out.println("Node Elements :");
        while(temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();

        input.close();
    }
}