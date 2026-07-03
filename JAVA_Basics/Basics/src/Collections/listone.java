package Collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class listone {
public static void main(String[] args) {
        
    List <String> items = new ArrayList<>();
    items.add("java");
    items.add("js");
    items.add("c");
    items.add("c++");
    items.add("python");
    items.add("html");
    items.add("css");
    items.add("node js");
    items.add("express js");
    items.add("jquery");
    items.add("bootstrap");
    items.add("java");
    System.out.println(items);

    int arr[] = {1,2,3,4,5};
    System.out.println(Arrays.toString(arr));
    System.out.println(items.get(0));
    // items.set(0, "Java");
    System.out.println("Size OF The List :"+items.size());
    // System.out.println(items.remove(0));
    System.out.println(items);
    System.out.println(items.indexOf("java"));
    System.out.println(items.isEmpty());
    items.clear();
    System.out.println(items);
    }    
}