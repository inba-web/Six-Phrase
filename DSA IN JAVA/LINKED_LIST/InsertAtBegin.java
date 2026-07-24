public class InsertAtBegin {
    static Node head = null;

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static void printList() {
        Node temp = head;
        System.out.println("Node Elements :");
        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println();
    }

    static void InsertAtBegins(int data){
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    static void InsertAtEnd(int data){
        Node newNoode = new Node(data);
        
    }

    public static void main(String[] args) {
        InsertAtBegins(10);
        InsertAtBegins(20);
        InsertAtBegins(30);
        InsertAtBegins(40);
        InsertAtBegins(50);

        printList();
    }
}