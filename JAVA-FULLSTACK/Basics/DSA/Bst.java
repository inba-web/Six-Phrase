public class BST {
    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            left = null;
            right = null;
        }
    }

    static Node insert(Node root, int data) {
        Node newNode = new Node(data);
        if (root == null) {
            root = newNode;
            return root;
        }
        Node temp = root;
        while (temp.right != null && data > temp.data) {
            temp = temp.right;
        }

        while (temp.left != null && data < temp.data) {
            temp = temp.left;
        }

        if (data < temp.data) {
            temp.left = newNode;
        }

        else if (data > temp.data) {
            temp.right = newNode;
        }

        else {
            Node safe;
            if (temp.right != null) {
                safe = temp.right;
                temp.right = newNode;
                if (safe.data > newNode.data) {
                    newNode.right = safe;
                } else {
                    newNode.left = safe;
                }
            } else {                                                        
                temp.right = newNode;
            }
        }

        return root;
    }

    public static void main(String[] args) {
        Node root = null;

        root = insert(root, 1);
        root = insert(root, 5);
        root = insert(root, 7);
        root = insert(root, 3);
        root = insert(root, 5);
        root = insert(root, 2);

        System.out.println(root.right.data);

    }

}
