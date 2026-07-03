package PROBLEMS;

import java.util.*;

public class ArrayListExample {

    public static void main(String[] args) {
        System.out.println("ArrayList Using String : ");
        ArrayList<String> list = new ArrayList<String>(); 
        list.add("Inba");
        list.add("Cybersecurity");
        list.add("Software Developer");
        list.add("BlockChain & Web3 Developer");

        System.out.println(list);

        System.out.println("ArrayList Using Double : ");
        ArrayList<Double> d_list = new ArrayList<>();
        d_list.add(10.99798359823488);
        d_list.add(1.930308409280942);
        d_list.add(4.377301038700237);
        d_list.set(0, 123.988237857638);
        d_list.remove(1);

        System.out.println(d_list);
        System.out.println(d_list.get(0));

        System.out.println("ArrayList Using Boolean : ");
        ArrayList<Boolean> b_list = new ArrayList<>();
        b_list.add(true);
        b_list.add(false);

        System.out.println(b_list);

        System.out.println("ArrayList Using Integer : ");
        ArrayList<Integer> i_list = new ArrayList<Integer>();
        i_list.add(10);
        i_list.add(39879328);
        i_list.add(10);
        i_list.remove(1);

        System.out.println(i_list);

        System.out.println("ArrayList Using Mixed : ");
        ArrayList<Object> mixed = new ArrayList<Object>();
        mixed.add(10);
        mixed.add("winner");
        mixed.add(true);
        mixed.add(1234564323);
        mixed.add(212.1212412412);

        System.out.println(mixed);
        System.out.println(mixed.contains(10)); 
        System.out.println(mixed.size());             

        System.out.println(mixed.get(0));
        for(int i = 0 ; i<mixed.size() ; i++){
            System.out.println(mixed.get(i));
        }

        // for(Object n : mixed){
        //     System.out.println(mixed.get(n));
        // }
    }
}
