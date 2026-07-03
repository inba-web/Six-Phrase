import java.util.Scanner;

public class Reverse {

    static class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static void printReverse(Node node) {
        if (node == null) {
            return;
        }
        printReverse(node.next);  
        System.out.print(node.data + " "); 
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Node head = null;
        int count = 0;

        while (count < 3) {
            Node newNode = new Node(sc.nextInt());
            newNode.next = head;
            head = newNode;
            count += 1;
        }

        Node temp = head;
        System.out.println("Original Order:");
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        System.out.println();

        System.out.println("Reverse Order:");
        printReverse(head);
        System.out.println();
    }
}
