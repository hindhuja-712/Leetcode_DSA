class Solution {
    public int peakValleyDifference(int[] nums) {
        int n=nums.length;
        int sp=0,sv=0;
        for(int i=1;i<n-1;i++)
        {
            if(nums[i]>nums[i-1]&&nums[i]>nums[i+1])
            sp=sp+nums[i];
            else if(nums[i]<nums[i-1]&&nums[i]<nums[i+1])
            sv=sv+nums[i];
        }
        return sp-sv;
    }
}