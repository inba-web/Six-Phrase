import java.util.Arrays;

public class Strings {
    public static void main(String[] args) {

        // String st = "Hello Programmers";
        // System.out.println((char) st.codePointAt(0));
        // System.out.println(st.substring(0, 5));
        // System.out.println(st.substring(5, 10));
        // System.out.println(st.subSequence(5, 10));
        // System.out.println(st.startsWith("hello"));
        // System.out.println(st.endsWith("ers"));
        // System.out.println(st.contains("rs"));

        // String[] strs = new String[4];
        // strs[0] = "one";
        // strs[1] = "two";
        // strs[2] = "three";
        // strs[3] = "four";

        // int p1 = 0 ,p2 = strs.length-1;

        // while(p1<p2){
        // String str = strs[p2];
        // strs[p2] = strs[p1];
        // strs[p1] = str;
        // p1++;
        // p2--;
        // }
        // System.out.println(Arrays.toString(strs));

        // String st = "Hai, hello, How are you?";

        // for(int i = st.length()-1 ; i>=0 ; i--){
        //     if(st.charAt(i) != '?' || st.charAt(i) != ',' )
        //     System.out.print(st.charAt(i));
        // }
        // System.out.println();

        StringBuilder sb = new StringBuilder("Hello");
        sb.setCharAt(0, 'A');
        System.out.println(sb);
    }
}
