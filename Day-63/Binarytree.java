class Binarytree
    {
         static class Node
             {
                 int data;
                 Node left;
                 Node right;
                 Node(int data)
                 {
                   this.data=data;
                   this.left=null;
                   this.right=null;
                 }
             }
        static class buildtree
            {     static int idx=-1;
                public static Node BuildTree(int[]nodes)
                  {
                      idx++;
                      if(nodes[idx]==-1)
                      {
                          return null;
                      }
                      Node newNode= new Node(nodes[idx]);
                      newNode.left=BuildTree(nodes);
                      newNode.right=BuildTree(nodes);
                      return newNode;
                  }
            }
         public static void preorder(Node root)
        {
            if(root==null)
            {
                   // System.out.print("-1"+" ");
                return;
            }
            System.out.print(root.data+" ");
            preorder(root.left);
            preorder(root.right);
        }
        // Count of nodes.
        public static  int countNodes(Node roots)
        {
            if(roots==null)
            {
                return 0;
            }
            return(countNodes(roots.left)+countNodes(roots.right))+1;
        }
        public  static  int sumofNodes(Node root)
        {
            if(root==null)
            {
                return 0;
            }
           int leftsum=sumofNodes(root.left);
           int rightSum=sumofNodes(root.right);
            return leftsum+rightSum+root.data;
        }
        // Calculate Diameter-No of nodes in longest path b/w leaves.
        public static  int diameter(Node root)
        {
            if(root==null)
            {
                return 0;
            }
            int leftDiameter=diameter(root.left);
            int RightDiameter=diameter(root.right);
            // int selfDiameter=(diameter(root.left)+diameter(root.right)+1);
            // return(Math.max(Math.max(leftDiameter,RightDiameter),selfDiameter));
             return(Math.max(Math.max(leftDiameter,RightDiameter),diameter(root.left)+diameter(root.right)+1));
        }
        public static void main(String args[])
        {
           int nodes[]={1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
            buildtree roots= new buildtree();
            Node root=roots.BuildTree(nodes);
            preorder(root);
            System.out.println();
            System.out.println("Counts of Nodes->"+countNodes(root));
            System.out.println();
            System.out.println("Counts of Nodes->"+sumofNodes(root));
            System.out.println();
            System.out.println("Counts of Nodes->"+diameter(root));
        }
    }