class bst
    {      static class Node
           {
                int data;
                Node left;
                Node right;
                 Node(int data)
                 {
                     this.data= data;
                     this.left=null;
                     this.right=null;
                 }
                
           }
//---------------------------<InOrder>-------------------------------------------------
             public static void inOrder(Node root)
             {
                 if(root==null)
                 {
                     return ;
                 }
                 inOrder(root.left);
                 System.out.print(root.data+" ");
                 inOrder(root.right);
                 
             }
//---------------------------------------<Height of Tree>---------------------------------
        public static  int treeHeight(Node root)
         {
             if(root==null)
             {
                 return 0;
             } 
                // int leftHeight= treeHeight(root.left);
                // int rightHeight= treeHeight(root.right);
                // return Math.max(leftHeight, rightHeight)+1;

          return Math.max(treeHeight(root.left), treeHeight(root.right))+1;
        }
//---------------------------------------<Count of Nodes>---------------------------------
             public static int  countNodes(Node root)
             {
                 if( root==null)
                 {
                     return 0;
                 }
              //  int left= countNodes(root.left);
              // int right= countNodes(root.right);
              // return left+right+1;
              return(countNodes(root.left)+countNodes(root.right))+1;
             }
//---------------------------------------<Sum of Nodes >---------------------------------

    public static  int sumOfnode(Node root)
         {
             
            if(root==null)
               {
                   return 0;    
               }
             int leftSum= sumOfnode(root.left);
             int  rightSum=sumOfnode(root.right);
             return  leftSum+rightSum+root.data;
        }
//--------------------------------------<Change Specific value>---------------------------
         public static  void changevalue(Node root ,  int key, int nodeValue)
           {
               if(root==null)
               {
                   return;
               }
               if(root.data==key)
               {
                   root.data=nodeValue;
               }
               changevalue(root.left, key,nodeValue);
               changevalue(root.right, key,nodeValue);
               
           }

        public static void main(String args[])
        {
            /*
                        1
                       / \
                      2   3
                     /\   /\
                    4  5 6  7
                        
            Height of tree =3;
            */
         Node root=  new Node(1);
          root.left= new Node(2);
          root.right= new Node(3);
          root.left.left= new Node(4);
          root.left.right= new Node(5);
          root.right.left= new Node(6);
          root.right.right= new Node(7);
          inOrder(root);
          System.out.println();
          System.out.println("Height of Tree ->"+treeHeight(root));
          System.out.println("Total Nodes"+countNodes(root));
          System.out.println("Sum of Nodes:"+sumOfnode(root));
          inOrder(root);
          changevalue(root, 5,10);
          System.out.println();
          inOrder(root);
        }
    } 