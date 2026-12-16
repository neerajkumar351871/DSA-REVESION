class Solution {
       static class TreeNode
           {
               int val;
               TreeNode left;
               TreeNode right;
               TreeNode(int data)
               {
                   this.val= data;
                   this.left=null;
                   this.right=null;
               }
           }
    
     public static TreeNode buildTree(int[]nums, int start, int end)
     {   
        if(start>end)
        {
            return null;
        }

        // Find Mid.
         int mid=(start+end)/2;
        TreeNode root= new TreeNode(nums[mid]);
        //Assign pointer.
        root.left=buildTree(nums, start, mid-1);
        root.right=buildTree(nums,mid+1, end);
        return root;
   }
    public  static TreeNode sortedArrayToBST(int[] nums) {
        return  buildTree(nums,0, nums.length-1);
    }
    public static void inOrder(TreeNode root)
    {
       if(root==null)
       {
           return;
       }
        inOrder(root.left);
        System.out.println(root.val);
        inOrder(root.right);
    }
    public static void  main(String args[])
    {
        int[]arr={-10,-3,0,5,9};
         TreeNode root= sortedArrayToBST(arr);
         inOrder(root);
        
    }
}