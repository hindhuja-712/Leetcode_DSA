class Solution {
    public int findMirrorException(int[] nums) {
        int n=nums.length;
        int rev=0;
        boolean flag=false;
        for(int i=0;i<n;i++)
        {
            int temp=nums[i];
            rev=0;
            flag=false;
            
            while(temp>0)
            {
                rev=rev*10+temp%10;
                temp/=10;
            }
            for(int j=0;j<n;j++)
            {
                if(nums[j]==rev)
                {
                    flag=true;
                }
                
            }
            if(flag==false)
            {
                return nums[i];
            }
            
        }
        return -1;
    }
}