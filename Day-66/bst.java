class bst
    {  
          static  class Node 
              {
                  int data;
                  Node left;
                  Node right;
                   Node( int data)
                  {
                      this.data=data;
                      this.right=null;
                      this.left=null;
                  }
              }
        public static   Node buildBst(Node root ,int val)
        {
               /* Step 1:- Search.
                  Step 2:- delete. */
            if(root==null)
            {
                return root= new Node(val);
            }

            if(root.data>val)
            {
                root.left=buildBst(root.left,  val);
            }
            else
            {
                root.right=buildBst(root.right, val);
            }
            return root;
        }
// --------------------Inorder tree.-----
        public static void inOrder(Node root)
        {
            if(root== null)
            {
                return ;
            }
            inOrder(root.left);
            System.out.print(root.data+" ");
            inOrder(root.right);
        }
//---------------- Search treeee----------
        public static  boolean search(Node  root, int key)
        {
          if( root==null)
            {
             return false;
            }
           if(root.data>key)
           {
               return search(root.left, key);
           }
            else if(root.data<key)
            {
                return search(root.right, key);
            }
            else
            {
                return true;
            }
        }
// Delete node value.
        public static Node deleteNode(Node root, int key)
        { 
          
          if(root.data>key)
          {
               root.left= deleteNode(root.left, key);
          }
         else if(root.data<key)
         {
             root.right = deleteNode(root.right, key);
         }
        else
          {
              // case 1:- leave Node
              if(root.left==null && root.right==null)
              {
                  return null;
              }
              // Case 2:- Single Node.
               if(root.right==null)
               {
                   return root.left;
               }
              else if(root.left==null)
              {
                  return root.right;
              }
              /* case 3:- Multiple  Nodes.  
                          find Inorder Successor.
                           copy than delete.
               */
              Node IS = inorderSuccessor(root.right);
              root.data= IS.data;
              root.right=deleteNode(root.right, IS.data);
           }
            return root;
        }
        
        public static  Node  inorderSuccessor(Node root)
        {
            while(root.left!=null)
                {
                    root = root.left;
                }
            return root;
        }
//------------------ Print in range----------------------
        public static void printInrange(Node root , int k1, int k2)
        {
           if(root==null)
           {
               return;
           }
            if(root.data>=k1 && root.data<=k2)
            {
              printInrange(root.left, k1, k2);
                System.out.print(root.data+" ");
              printInrange(root.right, k1,k2);
            }
            else if(root.data<k1)
            {
             printInrange(root.left, k1, k2);   
            }
            else
            {
                printInrange(root.right,k1, k2);
            }
            
        }
        public static void main(String args[])
        {
            int values[]={8,5,3,1,4,6,10,11,14};
            Node root=null;
            for(int i=0;i<values.length;i++)
                {
                    root = buildBst(root, values[i]);
                }
            inOrder(root);
            System.out.println();
            root= deleteNode(root, 4);
            inOrder(root);
            System.out.println();
            printInrange(root, 5, 12);
        } 
    }