package PROBLEMS;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class RotateList {
    public static Node head = null;
    public static Node tail = null;

    public static void insertAtEnd(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
            return;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
    }

    public static void printList(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

    public static Node rotateRight(Node head, int k) {
        if (head == null || head.next == null || k == 0) {
            return head;
        }

        int length = 1;
        Node temp = head;
        while (temp.next != null) {
            length++;
            temp = temp.next;
        }

        temp.next = head;
        int rotatePoint = length - k ;
        Node newTail = head;
        for (int i = 1; i < rotatePoint; i++) {
            newTail = newTail.next;
        }
        Node newHead = newTail.next;
        newTail.next = null;

        return newHead;
    }

    public static void main(String[] args) {

        insertAtEnd(1);
        insertAtEnd(2);
        insertAtEnd(3);
        insertAtEnd(4);
        insertAtEnd(5);

        System.out.println("Original list:");
        printList(head);

        int k = 2;
        Node newHead = rotateRight(head, k);

        System.out.println("\nRotated list by " + k + " positions:");
        printList(newHead);
    }
}