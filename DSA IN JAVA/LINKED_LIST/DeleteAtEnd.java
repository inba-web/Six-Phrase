class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }

    static Node head = null;
    static Node tail = null;

    static void InsertAtEnd(int data) {
        Node newNode = new Node(data);
        if(head == null){
            head = tail = newNode;
        }
        else{
            tail.next = newNode;
            tail = newNode;
        }
    }

    static void DeleteAtEnd() {
        
    }

    public static void main(String[] args) {

    }
}