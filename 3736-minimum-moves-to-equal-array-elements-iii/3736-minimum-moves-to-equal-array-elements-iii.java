class Solution {
    public int minMoves(int[] nums) {
        int max=0;
        int n=nums.length;
        for(int i=0;i<n;i++)
        {
            max=Math.max(max,nums[i]);
        }
        int count=0;
        for(int i=0;i<n;i++)
        {
            int a=max-nums[i];
            count+=a;
        }
        return count;
    }
}