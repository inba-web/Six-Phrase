public class Lists {
    static class Node {  
        int data;
        Node next,prev;

        Node(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }

        static Node insert(Node head, int data) {
            Node newNode = new Node(data);
            if (head == null) {
                head = newNode;
                head.next = head;
                head.prev = head;
                return newNode;    
            }
            Node temp = head;
            while (temp.next != head) {
                temp = temp.next;
            }
            newNode.prev = temp;   
            temp.next = newNode;
            head.prev = newNode;
            newNode.next = head;
            return head;
        }

        static void display(Node head) {
            Node temp = head;
            while(temp.next != head){
                temp = temp.next;
            }

            while (temp != head) {
                System.out.print(temp.data + " ");
                temp = temp.prev;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Node head = null;
        head = Node.insert(head, 10);
        head = Node.insert(head, 20);
        head = Node.insert(head, 30);

        Node.display(head); 
    }
}
