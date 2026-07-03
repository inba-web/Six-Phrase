import java.util.*;

public class DoublyLinkedList {

    static class Node {
        int data;
        Node next;
        Node prev;

        Node(int data){
            this.data = data;    
            this.prev = null;
            this.next = null;
        }
    }

        Node head = null;
        Node tail = null;   

        // Insert at end

        public void insert(int data){
            Node newNode = new Node(data);

            if(head == null){
                head = tail = newNode;
            } else{
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        // Display forward
        public void displayForward(){
            Node temp = head;
            int pos = 1;
            System.out.println("\nForward Traversal :");
            while(temp != null){
                System.out.println("Node " + pos + " Data: " + temp.data);
                temp = temp.next;
                pos++;
            }
        }

        // Display Backward
        public void displayBackward(){
            Node temp = tail;
            int pos = 1;
            System.out.println("\nBackward Traversal :");
            while(temp != null){
                System.out.println("Node " + pos + " Data: " + temp.data);
                temp = temp.prev;
                pos++;
            } 
        }

        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            DoublyLinkedList dll = new DoublyLinkedList();
            System.out.print("Enter Number of nodes to insert :");
            int n = input.nextInt();
            for(int i = 1; i<=n ; i++){  
                System.out.print("Enter data for node " + i + ": ");
                int data = input.nextInt();
                dll.insert(data);
            }

            dll.displayForward();

            dll.displayBackward();
        }
}