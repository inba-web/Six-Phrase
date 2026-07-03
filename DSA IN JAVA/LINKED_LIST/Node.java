public class Node {
    int data;
    Node next;
    public static void main(String[] args) {
        Node node1 = new Node();
        Node node2 = new Node();
        Node node3 = new Node(); 

        node1.data = 10;
        node1.next = node2;

        node2.data = 20;
        node2.next = node3;

        node3.data = 30;
        node3.next = null;
        
        Node temp = node1; 

        System.out.println("Linked List Elements :"); 
        while(temp != null){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
    }
}