class Node{
    int data;
    Node next;
    Node(int data){
        this.data = data;
        this.next = null;
    }
}

public class MergeLinked1 {

    public static void Merge(Node n1, Node n2){
        Node temp = n1;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = n2;

        Node n3 = n1;
        while(n3 != null){
            System.out.print(n3.data+" ");
            n3 = n3.next;
        }
    }

    public static void main(String[] args) {
        Node newNode = new Node(10);
        newNode.next = new Node(20);

        Node newNode2 = new Node(30);
        newNode2.next = new Node(40);

        Merge(newNode, newNode2);

    }
}