package PROBLEMS;
import java.util.*;
public class listProb {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter Size Of The List : ");
        int size = input.nextInt();
        input.nextLine();
        ArrayList<String> list = new ArrayList<>();

        for(int i = 0 ; i<size ; i++){
            String str = input.nextLine();
            list.add(str);
        }

        for(int i = 0 ; i<list.size() ; i++){
            if(!(list.get(i).endsWith("s"))){
                list.remove(i);
                i--;
            }
        }
        System.out.println(list);

    }
}