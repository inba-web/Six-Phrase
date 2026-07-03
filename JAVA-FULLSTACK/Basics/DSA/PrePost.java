import java.util.*;

public class PrePost {
    static int postfix(String st) {
        Stack<Integer> stack = new Stack<>();

        for (char ch : st.toCharArray()) {
            if (Character.isDigit(ch)) {
                stack.push(ch - '0');
            } else {
                int b = stack.pop(), a = stack.pop();
                switch (ch) {
                    case '+':
                        stack.push(a + b);
                        break;

                    case '-':
                        stack.push(a - b);
                        break;

                    case '*':
                        stack.push(a * b);
                        break;

                    case '/':
                        stack.push(a / b);
                        break;

                }
            }
        }
        return stack.peek();
    }

    static int prefix(String st) {

        Stack<Integer> stack = new Stack<>();

        for(int i = st.length()-1 ; i>=0 ; i--) {
            char ch = st.charAt(i);
            if (Character.isDigit(ch)) {
                stack.push(ch - '0');
            } else {
                int a = stack.pop(), b = stack.pop();
                switch (ch) {
                    case '+':
                        stack.push(a + b);
                        break;

                    case '-':
                        stack.push(a - b);
                        break;

                    case '*':
                        stack.push(a * b);
                        break;

                    case '/':
                        stack.push(a / b);
                        break;

                }
            }
        }
        return stack.peek();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter Any String : ");
        String st = input.nextLine();
        System.out.println(postfix(st));
        System.out.println(prefix(st));

        input.close();
    }
}
