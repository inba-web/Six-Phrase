public class BasicTree {

    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public static void preOrder(Node tree){

    //     10
    //    /  \
    //   5    20
    //  / \   / \
    // 2   7 15 30


        if(tree == null) return;
        System.out.print(tree.data + " ");
        preOrder(tree.left);
        preOrder(tree.right);
    }

    public static void main(String[] args) {
        Node newNode = new Node(10);
        newNode.left = new Node(5);
        newNode.right = new Node(20);
        newNode.left.left = new Node(2);
        newNode.left.right = new Node(7);
        newNode.right.left = new Node(15);
        newNode.right.right = new Node(30);

        preOrder(newNode);
    }
}
