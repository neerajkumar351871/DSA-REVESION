class binaryTree
{
 static class Node
 {
    int data;
    Node left;
    Node right;
    public Node(int data)
    {
        this.data= data;
        this.left=null;
        this.right=null;
    }

 }
   static class BinaryTree
   {
      static  int idx=-1;
      public static Node buildTree(int[]nodes)
      {
         idx++;
        if(nodes[idx]==-1)
        {
            return null;
        }
        Node newNode= new Node(nodes[idx]);
         newNode.left=buildTree(nodes);
         newNode.right=buildTree(nodes);
         return newNode;
      }
   //------------------PRE ORDER-------------------
  //        1:-ROOTnNODE.
 //         2:-LEFT NODE. 
//          3:-RIGHT NODE
    public static  void preOrder(Node root)
    {
        if(root==null)
        {
          return;
        }
        System.out.print(root.data+" ");
        preOrder(root.left);
        preOrder(root.right);

    }
    //------------------IN ORDER-------------------
   //          1:- LEFTNODE.
  //           2:- ROOTNODE.
 //            3:- RIGHTNODE .
    public static  void inOrder(Node root)
    {
      if(root==null)
      {
        return;
      }
      inOrder(root.left);
      System.out.print(root.data+" ");
      inOrder(root.right);

    }
    //------------------POST ORDER-------------------
   //          1:- LEFTNODE.
  //           2:- RIGHTNODE.
 //            3:- ROOTNODE. 
   public  static void postOrder(Node root)
   {
     if(root==null)
     {
      return;
     }
     postOrder(root.left);
     postOrder(root.right);
     System.out.print(root.data+" ");
     }
   }public static void main(String[] args) {

    int arr[] = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};

    BinaryTree tree = new BinaryTree();
    Node root = tree.buildTree(arr);

    System.out.println("\n================================");
    System.out.println("       BINARY TREE OUTPUT");
    System.out.println("================================");

    System.out.println("\nRoot Node : " + root.data);

    System.out.println("\n--------- PREORDER ---------");
    tree.preOrder(root);

    System.out.println("\n\n--------- INORDER ----------");
    tree.inOrder(root);

    System.out.println("\n\n--------- POSTORDER --------");
    tree.postOrder(root);

    System.out.println("\n\n================================");
    System.out.println("       EXECUTION COMPLETED");
    System.out.println("================================");
}
  }
