import java.util.*;
class height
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
    // ------------------------Calculate height------------------------.
    public static int calHeight(Node root)
    {
        if(root==null)
        {
            return 0;
        }
        // int left=calHeight(root.left);
        // int right=calHeight(root.right);
        // return Math.max(left, right)+1;
        return Math.max(calHeight(root.left),calHeight(root.right))+1;
    }
    //---------------------------------Count of Nodes---------------------------------
    public static int countNodes(Node root)
    {
        if(root==null)
        {
            return 0;
        }
        int left=countNodes(root.left);
        int right=countNodes(root.right);
        return left+right+1;
    }
//---------------------------------SUM OF NODES---------------------------------
  public static  int sumofNodes(Node root)
  {
    if(root==null)
    {
        return 0;
    }
        int left= sumofNodes(root.left);
        int right=sumofNodes(root.right);
        return left+right +root.data;
  }

    public static void main(String[] args) {
        /*
                     1
                    / \
                   2   3 
                  /\   /\
                 4  5 6  7
        */
       Node root= new Node(1);
       root.left=new Node(2);
       root.right= new Node(3);
       root.left.left= new Node(4);
       root.left.right= new Node(5);
       root.right.left= new Node(6);
       root.right.right= new Node(7);
       System.out.println("CALCULATE  HEIGHT->"+calHeight(root));
       System.out.println("CALCULATE  NODES->"+countNodes(root));
       System.out.println("SUM OF NODES :"+sumofNodes(root));


    }
}