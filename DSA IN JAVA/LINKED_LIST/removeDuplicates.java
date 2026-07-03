class Node{
    int data;
    Node next;
    Node(int data){
        this.data = data;
        this.next = null;
    }
}
public class removeDuplicates {
    static void removeDuplicate(Node head){
        Node current = head;
        while(current != null){
            Node runner = current;

            while(runner.next != null){
                if(runner.next.data == current.data){
                    runner.next = runner.next.next;
                }else{
                    runner = runner.next;
                }
            }
            current = current.next;
        }
    }

    static void printList(Node head){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data+"->");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(10);
        head.next.next.next = new Node(30);
        head.next.next.next.next = new Node(20);

        System.out.println("Before Removing Duplicates : ");
        printList(head);

        System.out.println("After Removing Duplicates : ");
        removeDuplicate(head);
        printList(head); 
    }
}