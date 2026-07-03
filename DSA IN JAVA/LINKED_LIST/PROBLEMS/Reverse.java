import java.util.ArrayList;

public class Reverse {
    int data;
    Reverse next;
    public static void main(String[] args) {
        Reverse node1 = new Reverse();
        Reverse node2 = new Reverse();
        Reverse node3 = new Reverse();

        node1.data = 10;
        node1.next = node2;

        node2.data = 20;
        node2.next = node3;

        node3.data = 30;
        node3.next = null;

        Reverse temp = node1;
        ArrayList<Integer> values = new ArrayList<>();

        while( temp != null){
            values.add(temp.data);
            temp = temp.next;
        }


        System.out.println("Reverse Elements of the Node :");
        for(int i = values.size()-1 ; i>=0 ; i--){
            System.out.print(values.get(i));
            if(i != 0){
                System.out.print(" -> ");
            } 
        }        
        System.out.println();

    }
}