
class bst {
    static class Node {
        int val;
        Node left;
        Node right;

        Node(int data) {
            this.val = data;
            this.left = null;
            this.right = null;
        }
    }

    public static Node buildTree(Node root, int values) {
        if (root == null) {
            return new Node(values);
        }

        if (root.val > values) {
            root.left = buildTree(root.left, values);
        } else {
            root.right = buildTree(root.right, values);
        }

        return root;
    }

    public static void inOrder(Node root) {
        if (root == null) {
            return;
        }

        inOrder(root.left);
        System.out.print(root.val + " ");
        inOrder(root.right);
    }

    public static boolean validationcheck(Node root, Node min, Node max) {
        if (root == null) {
            return true;
        }

        if (min != null && root.val <= min.val) {
            return false;
        }

        if (max != null && root.val >= max.val) {
            return false;
        }

        return validationcheck(root.left, min, root)
            && validationcheck(root.right, root, max);
    }

    public static void main(String args[]) {
        int values[] = {2, 1, 3};

        Node root = null;

        for (int i = 0; i < values.length; i++) {
            root = buildTree(root, values[i]);
        }

        inOrder(root);
        System.out.println();

        if (validationcheck(root, null, null)) {
            System.out.println("Valid");
        } else {
            System.out.println("Not Valid");
        }
    }
}
