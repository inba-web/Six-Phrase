public class DoublyLinked {

    static class Node {
        int data;
        Node next;
        Node prev;
    }  

    public static void main(String[] args) {
        Node n1 = new Node();
        Node n2 = new Node(); 
        Node n3 = new Node();

        n1.data = 11;
        n2.data = 22;
        n3.data = 33;

        n1.next = n2; 
        n1.prev = null;

        n2.next = n3;
        n2.prev = n1;

        n3.next = null;
        n3.prev = n2;

        Node temp = n1;

        System.out.println("This is using next :");
        while(temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        System.out.println();
        Node temp2 = n3;

        System.out.println("This is using prev :");
        while(temp2 != null){
            System.out.print(temp2.data + " ");
            temp2 = temp2.prev;  
        }

        System.out.println();
    }
}       