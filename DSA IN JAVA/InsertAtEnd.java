class Node {
    int data;
    Node next;

    Node(int value) {
        data = value;
        next = null;
    }
}

public class InsertAtEnd {
    static Node head = null;
    static Node tail = null;

    static void insertAtEnd(int value) {
        Node newNode = new Node(value); 

        if (head == null) {          
            head = tail = newNode; 
        } else {
            tail.next = newNode;  
            tail = newNode;       
        }
    }

    static void printList() {
        Node temp = head;
        System.out.println("Node Elements:");
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        insertAtEnd(10);
        insertAtEnd(20);
        insertAtEnd(30);
        insertAtEnd(40);
        insertAtEnd(50);

        printList();
    }
}
