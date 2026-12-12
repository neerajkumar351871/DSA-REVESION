import java.util.*;
class bst
    {
// Create a node.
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
//  build a tree.
        public static Node buildTree(Node root, int value)
        {
            if(root==null)
            {
                return  root= new  Node(value);
            }
            if(root.data>value)
            {
                root.left=buildTree(root.left,value);
            }
            else
            {
                root.right=buildTree(root.right,value);
            }
            return root;
        }
// InOrder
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
// Search Element;
        public static boolean  searchTree(Node root, int key)
        {
            if(root==null)
            {
                return false;
            }
               
            if(root.data==key)
           {
                    return true;
            }
             else if(root.data>key)
            {
                return searchTree(root.left, key);
            }
        
            else
            {
                return searchTree(root.right, key);
            }
        }
// Delete Node.
        public static Node deleteNode(Node root, int key)
        {
            // 1->Search Node.
            // 2->Delete Node.
            if(root==null)
            {
                return null;
            }
            // Search.
            if(root.data>key)
            {
                root.left=deleteNode(root.left, key);
            }
            else if(root.data<key)
            {
                root.right= deleteNode(root.right, key);
            }
            else
            {
                // Value is find.
                // 1:- Leave Node.
                if(root.left==null && root.right==null)
                {
                    return null;
                }
                //  2:-Single child.
                 if(root.left==null)
                 {
                   return  root.right;
                 }
                else if(root.right==null)
                {
                    return root.left;
                }
 
                // Multile Nodes.
                Node is= inOrderSucessor(root.right);
                root.data= is.data;
                root.right=deleteNode(root.right, is.data);
             }
            return  root;
        }
        public static Node inOrderSucessor(Node root)
        {
             while(root.left!=null)
                 {
                     root =root.left;
                 }
            return root;
        }
// Print in range.
        public static void printInrange(Node root, int key1, int key2)
        {
            if(root==null)
            {
                return;
            }
            if(root.data>=key1 && root.data<=key2)
            {
               printInrange(root.left, key1, key2);
               System.out.print(root.data+" ");
               printInrange(root.right,key1, key2);
            }
             else if(root.data>key1)
             {
                 printInrange(root.left, key1, key2); 
             }
             else
             {
                 printInrange(root.right, key1, key2);
             }
        }

// Root to leaf Node.
        public static void printpath(ArrayList<Integer> path)
        {
         for(int i=0;i<path.size();i++)
             {
                 System.out.print(path.get(i)+"->");
             }
            System.out.println("Null");
        }
        public static void rootToleaf(Node  root, ArrayList<Integer>path)
        {
            if(root==null)
            {
                return;
            }
            path.add(root.data);
            if(root.left==null && root.right==null)
            {
                printpath(path);
            }
            
            rootToleaf(root.left,path);
            rootToleaf(root.right, path);
            path.remove(path.size()-1);
            
        }
        public static void main(String args[])
        {
             // int values[]={8,5,3,1,4,6,10,11,14};
                int values[]={8,5,3,6,10,11,14};
             Node root=null;
            for(int i=0;i<values.length;i++)
                {
                    root=buildTree(root, values[i]);
                }
            inOrder(root);
            // System.out.println();
            // System.out.println(searchTree(root, 4));
            // System.out.println();
            // deleteNode( root, 5);
            // inOrder(root);
            // System.out.println();
            // printInrange(root,5, 12);
             System.out.println();
            rootToleaf(root, new ArrayList<>());
            
            
            
        }
    }