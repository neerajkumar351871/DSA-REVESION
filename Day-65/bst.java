class bst
    {  // Node have to point right or left.
        static class Node
        {
            int data;
            Node left;
            Node right;
            Node(int data)
            {
                        this.data= data; 
            }
        }
         public static Node insert(Node root, int val)
        {
            if(root==null)
            {
                root= new Node(val);
                return  root;
            }
            if(root.data>val)
            {  // left subtree.
                root.left=insert(root.left, val);
            }
            else
            {
               root.right=insert(root.right, val);
            }
            return root;
        }
         public static void inOrder(Node  root)
        {
            if(root==null)
            {
                return;
            }
            inOrder(root.left);
            System.out.println(root.data);
            inOrder(root.right);
        }
        public static  boolean  searchTree(Node root ,int key)
        {   //Base case.
            if(root==null)
            {
                return false;
            }
            
            if(root.data==key)
            {
                return true;
            }
            else if( root.data>key)
            {
                return searchTree(root.left,key);
            }
            else
                {
                return searchTree(root.right,key);
                }
        
        }
        public static void main(String args[])
        {
            int values[]={5,4,3,2,1,7,8,9,6,10};
            Node root=null;
            for(int i=0;i<values.length;i++)
                {
                 root=insert(root, values[i]);
                }
            inOrder(root);
            System.out.println(" Available element :-"+ searchTree(root, 10));
            
        }
    }