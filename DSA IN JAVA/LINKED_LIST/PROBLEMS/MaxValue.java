public class MaxValue {
    static class Node{
        int data;
        Node next;
    }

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

        int max = Integer.MIN_VALUE;

        Node temp = node1;
        while(temp != null){
            if(temp.data > max){
                max = temp.data;
            }
            temp = temp.next;
        }

        System.out.println("Maximum Element in the Node : "+max); 
    }
}