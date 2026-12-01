import java.util.*;
class binary_tree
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
    public static void Printtree(Node root)
    {
        if(root==null)
        {
            return;
        }
        System.out.println(root.data);
        Printtree(root.left);
        Printtree(root.right);
    }
     public static void levelorder(Node root)
    {
        if(root==null)
        {
            return;
        }
      Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null);
        while(!q.isEmpty())
            {
                Node currNode= q.remove();
                if(currNode==null)
                {
                    System.out.println();
                    if(q.isEmpty())
                    {
                        break;
                    }
                    else
                    {
                    q.add(null);
                    }
                    }
                else
                {
                    System.out.print(currNode.data+" ");
                    if(currNode.left!=null)
                    {
                        q.add(currNode.left);
                    }
                     if(currNode.right!=null)
                    {
                        q.add(currNode.right);
                    }
                    
                }
                 
               
                  
            }
        
    }
    public static  int heightofTree(Node root)
    {
        if(root==null)
        {
            return 0;
        }
     return Math.max(heightofTree(root.left),heightofTree(root.right)+1);
    }
    public  static void main(String args[])
    {
        Node root= new  Node(1);
        root.left=new Node(2);
        root.right= new Node(3);
        root.left.left= new Node(4);
        root.left.right= new Node(5);
        root.right.left= new Node(6);
        root.right.right= new Node(7);
        Printtree(root);
        levelorder(root);
        System.out.println("LENGTH OF TREE->"+heightofTree(root));
        
    }
}