public class Constructor {

    static class Node{
        int data;
        Node next;
        Node(int data,Node next){
            this.data = data;
            this.next = next;
        }
    }

    public static void main(String[] args) {
        Node node3 = new Node(11,null);
        Node node2 = new Node(22,node3);
        Node node1 = new Node(33,node2); 

        node1.next = node2;
        node2.next = node3;
        node3.next = null;

        Node temp = node1;

        System.out.println("Node Elements :");
        while(temp != null){
            System.out.print(temp.data);
            if(temp.next != null){
                System.out.print(" -> ");
            }
            temp = temp.next;
        }
        System.out.println();
    }
}

