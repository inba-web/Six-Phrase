import java.util.EmptyStackException;

public class stack {

    static int max = 10, top = -1, stack[] = new int[max];

    static boolean isEmpty() {
        return top == -1;
    }

    static boolean isFull() {
        return top == max - 1;
    }

    static void push(int data) {
        if (!isFull()) {
            stack[++top] = data;
        } else {    
            throw new StackOverflowError();
        }
    }

    static int pop() {
        if (!isEmpty()) {
            return stack[top--];
        }else{
            throw new EmptyStackException();
        }
        // return -1;
    }

    public static void main(String[] args) {
        push(10);
        push(20);
        push(30);
        push(40);
        pop();
        System.out.println(pop());
    }
}
