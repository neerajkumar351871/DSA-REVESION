class RotateArray
{
     public  void reverArray(int[] array, int start, int end)
     {
        while(start<end)
        {
          int temp = array[start];
          array[start]=array[end];
          array[end]=temp;
          start++;
          end--;
        }
     }
    public void rotate(int[] nums, int k) {
        k= k%nums.length;
        reverArray(nums,0,nums.length-1);
        reverArray(nums,0,k-1);
        reverArray(nums,k,nums.length-1);
    }
    public static void printArray(int nums[])
    {
        for(int i=0;i<nums.length;i++)
        {
        System.out.print(nums[i]+" ");
        }
    }
    public static void main(String args[])
    {   RotateArray  calling= new RotateArray();
        int[]nums={1,2,3,4,5,6,7};
        int k=3;
        calling.printArray(nums);
        calling.rotate(nums, k);
        System.out.println();
        calling.printArray(nums);
    }
}