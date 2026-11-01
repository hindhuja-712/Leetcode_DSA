class Solution {
    public int minMergedInteger(int[] nums) {
        int n=nums.length;
        int min=Integer.MAX_VALUE;
        String [] arr=new String[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=String.valueOf(nums[i]);
        }
        for(int i=0;i<n-1;i+=2)
        {
            String temp=arr[i]+arr[i+1];
            //IO.println(temp);
           min=Math.min(Integer.parseInt(temp),min);
        }
        return min;
    }
}