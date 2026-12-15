class  bst
    {  //Sorted array to Balancec tree.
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
         public static TreeNode  buildTree(int[]arr, int start, int end)
        {
            if(start>end)
            {
                return null;
            }
             int mid= (start+end)/2;
            TreeNode  root= new TreeNode(arr[mid]);
            root.left=buildTree(arr, start, mid-1);
            root.right=buildTree(arr,  mid+1, end);
            return root;
        }
        public static void inOrder(TreeNode root)
        {
            if(root==null)
            {
                return;
            }
            inOrder(root.left);
            System.out.print(root.val+" ");
            inOrder(root.right);
        }
        public static void main(String args[])
        {
             int  values[]={3,5,6,8,10,11,12};
            TreeNode root=buildTree(values, 0,values.length-1);
            inOrder(root);
            
            
            
        }
    }