class Solution {
    public boolean isMonotonic(int[] nums) {
        boolean iflag=true;
        boolean dflag=true;
        for(int i=0;i<nums.length-1;i++)
        {
            if(nums[i]>nums[i+1])
            {
                iflag=false;
            }
        }
        for(int i=0;i<nums.length-1;i++)
        {
            if(nums[i]<nums[i+1])
            {
                dflag=false;
            }
        }
        return iflag||dflag;
    }
}