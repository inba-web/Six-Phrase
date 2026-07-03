package PROBLEMS;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class MergeSortedList {
    public static Node Merge(Node l1, Node l2) {
        Node node = new Node(0);    
        Node temp = node;

        while (l1 != null && l2 != null) {
            if (l1.data < l2.data) {
                temp.next = l1;
                l1 = l1.next;
            } else {
                temp.next = l2;
                l2 = l2.next;
            }
            temp = temp.next;
        }

        if (l1 != null)
            temp.next = l1;
        if (l2 != null)
            temp.next = l2;

        return node.next; 
    }

    public static void printList(Node head){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        Node newNode = new Node(1);
        newNode.next = new Node(4);
        newNode.next.next = new Node(6);

        Node node = new Node(2);
        node.next = new Node(3);
        node.next.next = new Node(5);

        printList(Merge(newNode, node));
    }
}
