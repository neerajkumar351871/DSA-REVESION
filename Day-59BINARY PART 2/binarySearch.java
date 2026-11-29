import java.util.HashMap;
import java.util.Set;
class binarySearch
{
    // static class Node
    // {
    //     int data;
    //     Node left;
    //     Node right;
    //     Node(int data)
    //     {
    //         this.data=data;
    //         this.left=null;
    //         this.right=null;
    //     }
         
    // }
    //  public static void print(Node root)
    //  {
    //     if(root==null)
    //     {
    //         return;
    //     }
    //     System.out.print(root.data+" ");
    //     print(root.left);
    //     print(root.right);
    //  }
    // public static void main(String args[])
    // {
    //   Node root= new Node(1);
    //   root.left= new Node(2);
    //   root.right= new Node(3);
    //   root.left.left= new Node(4);
    //   root.left.right= new Node(5);
    //   root.right.left= new Node(6);
    //   root.right.right= new Node(7);
    //   print(root);
    // }

    public static void main(String args[])
    {
        HashMap<String, Integer> ans= new HashMap<>();
        // Insert element.
        // Time complexity. 0(1);
        ans.put("India",150);
        ans.put("China",150);
        ans.put("US",50);
        System.out.println(ans);

        // Get element.o(1);
        System.out.println("India Population"+ans.get("India"));
        // if have no value;
        System.out.println(ans.get("Pak"));

        //  Contains key.o(1)-> return true or false.
        System.out.println(ans.containsKey("US"));
        System.out.println(ans.containsKey("Neeraj"));

        // Remove operation.o(1)
        System.out.println(ans.remove("US"));
        System.out.println(ans.remove("Neeraj"));
        System.out.println(ans);

        // Contains all keys.
        // Key set.
        Set<String> allKeys= ans.keySet();// o(1).
        System.out.println(allKeys);
        // for(String data: allKeys)
        // {
        //     System.out.println("KEYS->"+data+ "->VALUES ->"+ans.get(data));
        // }
     
        
    }
}