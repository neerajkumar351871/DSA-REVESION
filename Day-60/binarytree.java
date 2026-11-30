
class binarytree
{
    static class Node
    {
        int data;
        Node left;
        Node right;

        Node(int data)
        {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    // Check whether two trees are identical
    public static boolean isIdenticcal(Node node, Node subRoot)
    {
        if(node == null && subRoot == null)
        {
            return true;
        }

        if(node == null || subRoot == null ||
           node.data != subRoot.data)
        {
            return false;
        }

        if(!isIdenticcal(node.left, subRoot.left))
        {
            return false;
        }

        if(!isIdenticcal(node.right, subRoot.right))
        {
            return false;
        }

        return true;
    }

    // Check whether subtree exists
    public static boolean isSubtree(Node root, Node subRoot)
    {
        if(root == null)
        {
            return false;
        }

        if(root.data == subRoot.data)
        {
            if(isIdenticcal(root, subRoot))
            {
                return true;
            }
        }

        return isSubtree(root.left, subRoot) ||
               isSubtree(root.right, subRoot);
    }

    public static void main(String args[])
    {
        Node tree = new Node(1);

        tree.left = new Node(2);
        tree.right = new Node(3);

        tree.left.left = new Node(4);
        tree.left.right = new Node(5);

        tree.right.left = new Node(6);
        tree.right.right = new Node(7);

        Node subtree = new Node(2);

        subtree.left = new Node(4);
        subtree.right = new Node(5);

        System.out.println(isSubtree(tree, subtree));
    }
}
