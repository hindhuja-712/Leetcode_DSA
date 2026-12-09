class Solution {
    public int sumOddLengthSubarrays(int[] nums) {
        int n=nums.length;
        int sum=0,fin=0;
        for(int i=0;i<n;i++)
        {
            for(int len=1;i+len<=n;len+=2)
            {
                sum=0;
                for(int j=i;j<i+len;j++)
                {
                    sum=sum+nums[j];
                }
                fin=fin+sum;
            }
        }
        return fin;
    }
}