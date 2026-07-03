public class Count {

    int data;
    Count next;

    public static void main(String[] args) {
        Count node1 = new Count();
        Count node2 = new Count();
        Count node3 = new Count();

        node1.data = 10;
        node1.next = node2;

        node2.data = 20;
        node2.next = node3;

        node3.data = 30;
        node3.next = null;

        int count = 0;

        Count temp = node1;

        while(temp != null){
            count+=1;
            temp = temp.next;
        }

        System.out.print("Count of the node numbers :" + count);
    }
}

