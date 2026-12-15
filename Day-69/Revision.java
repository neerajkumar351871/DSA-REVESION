class Revision
    {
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
        // First .
        public static TreeNode buildTree(int[]nums,int start, int end)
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
        // Second.
        public static TreeNode bstTree(TreeNode root, int values)
        {
            if(root==null)
            {
                return  root=new TreeNode(values);
            }
            if(root.val>values)
            {
                root.left=bstTree(root.left, values);
            }
            else
            {
                root.right=bstTree(root.right, values);
            }
            return root;
        }
        
        // Inorder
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
        // Delete Nodes.
        public static TreeNode deleteNode(TreeNode root, int key)
        {
                if(root==null)
                {
                    return null;
                }
            if(root.val>key)
            {
                root.left=deleteNode(root.left, key);
            }
            else if(root.val<key)
                {
                root.right= deleteNode(root.right,key);
                }
            else
            {
                 // Leafe NOde.
                if(root.left==null && root.right==null)
                {
                    return null;
                }
                // Single NOde.
                if(root.left==null)
                {
                     return root.right;
                }
                else if(root.right==null)
                {
                    return root.left;
                }
                // Multiple child.
                TreeNode is= inOrderSucessor(root.right);
                root.val= is.val;
                root.right=deleteNode(root.right,is.val);
            }
            return  root;
        }
        public static TreeNode inOrderSucessor(TreeNode root)
        {
            while(root.left!=null)
                {
                    root=root.left;
                }
            return root;
        }
        
        public  static void main(String args[])
        {
            int arr[]={8,5,3,6,10,11,14};
            
            // TreeNode root=buildTree(arr,0, arr.length-1);
            // inOrder(root);
            TreeNode root=null;
            for(int i=0;i<arr.length;i++)
                {
                    root=bstTree(root,arr[i]);
                }
            inOrder(root);
            System.out.println();
            TreeNode roots=deleteNode(root,8);
            inOrder(root);            
            
            
        }
    }