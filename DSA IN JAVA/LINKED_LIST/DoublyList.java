class Nodes {
    int data;
    Nodes next, prev;

    Nodes(int data) {
        this.data = data;
    }
}

public class DoublyList {
    private static Nodes head = null;
    private static Nodes tail = null;

    public static void insertAtEnd(int data) {
        Nodes newNodes = new Nodes(data);
        if(head == null){
            head = tail = newNodes;
        }else{
            newNodes.prev = tail;
            tail.next = newNodes;
            tail = newNodes;
        }
    }

    public static void displayForward() {
        Nodes temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println(); 
    }

    public static void displayBackward(){
        Nodes temp = tail;
        while(temp != null){
            System.out.print(temp.data+" ");
            temp = temp.prev;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        insertAtEnd(10);
        insertAtEnd(20);
        insertAtEnd(30); 
        insertAtEnd(40);
        insertAtEnd(50);

        System.out.println("Doubly Linked List Forward:");
        displayForward();


        System.out.println("Doubly Linked List Backward:");
        displayBackward();
    }
}
