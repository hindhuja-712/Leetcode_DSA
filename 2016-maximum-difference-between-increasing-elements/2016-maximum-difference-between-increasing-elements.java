class Solution {
    public int maximumDifference(int[] nums) {
        int n=nums.length;
        int max=-1;
        for(int ii=0;ii<n;ii++)
        {
            for(int j=0;j<n;j++)
            {
                if(ii<j&&nums[ii]<nums[j])
                {
                  max=Math.max(max,nums[j]-nums[ii]);
                }
            }
        }
        return max;
    }
}