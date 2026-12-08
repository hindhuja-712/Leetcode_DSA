class Solution {
    public int waysToSplitArray(int[] nums) {
       int n=nums.length;
       long sum=0,count=0;
       for(int i=0;i<n;i++)
       {
        sum=sum+nums[i];
       } 
       long temp=0;
       for(int i=0;i<n-1;i++)
       {
        temp=temp+nums[i];
        //temp=temp+sum-nums[i];
        long fin=sum-temp;
        if(temp>=fin)
        count++;
       }
       return (int)count;
    }
}