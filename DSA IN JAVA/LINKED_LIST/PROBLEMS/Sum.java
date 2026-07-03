public class Sum {
    int data;
    Sum next;
    public static void main(String[] args) {
        Sum node1 = new Sum();
        Sum node2 = new Sum();
        Sum node3 = new Sum();

        node1.data = 10;
        node1.next = node2;

        node2.data = 20;
        node2.next = node3;

        node3.data = 30;
        node3.next = null;

        int sum = 0;

        Sum temp = node1;

        while(temp != null){
            sum += temp.data;
            temp = temp.next; 
        }

        System.out.println("Sum of the Node Elements :" +sum);    
    }    
}