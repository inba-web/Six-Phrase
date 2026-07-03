package ZOHO;

public class stringExpand {

    static void StringExpand(String s){
        StringBuilder result = new StringBuilder();
        for(int i = 0 ; i<s.length()-1 ; i+=2){
            char ch = s.charAt(i);
            int count = s.charAt(i+1) - '0';

            for(int j = 0 ; j<count ; j++){
                result.append(ch);
            }
        }

        System.out.println(result.toString());
    }
    public static void main(String[] args) {
        // System.out.println(StringExpand("a1b5"));
        StringExpand("a1b2c3d4e5");
        
    }
}