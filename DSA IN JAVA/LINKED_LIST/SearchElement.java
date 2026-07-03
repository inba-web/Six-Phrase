class Node{
    int data;
    Node next;
    Node(int data) {this.data = data; }
}

public class SearchElement {

    Node head;

    public boolean Search(int key){ 
        Node temp = head;
        while(temp != null){
            if(temp.data == key){
                return true;
            }
            temp = temp.next;
        }

        return false;
    } 

    public static void main(String[] args) {
        SearchElement list = new SearchElement();
        list.head = new Node(10);
        list.head.next = new Node(20);
        System.out.println(list.Search(20)); // true
        System.out.println(list.Search(50)); // false
    }
}
