package PROBLEMS;


public class removeFront {
    public static NodeS head = null;

    public static NodeS insertAtEnd(int data){
        NodeS newNodeS = new NodeS(data);

        if(head == null) return head = newNodeS; 
        else{
            NodeS temp = head;
            while(temp.next != null){
                temp = temp.next;
            }
            temp.next = newNodeS;
            temp = newNodeS;
            return temp;
        }
    }

    public static void printList(NodeS head){
        NodeS temp = head;
        while(temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

    public static NodeS remove(NodeS head,int k){
        NodeS temp = head;
        for(int i = 1 ; i<k ; i++){
            temp = temp.next;
        }
        temp.next = temp.next.next;
        return head;
    }
    public static void main(String[] args) {
        insertAtEnd(10);
        insertAtEnd(20);
        insertAtEnd(30);
        insertAtEnd(40);
        insertAtEnd(50);

        System.out.println("Before Removing Elements : ");
        printList(head); 
        System.out.println();

        remove(head, 2);
        System.out.println("After Removing Elements : ");
        printList(head);
    }
}