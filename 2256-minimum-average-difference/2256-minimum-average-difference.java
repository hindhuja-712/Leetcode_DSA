class Solution {
    public int minimumAverageDifference(int[] nums) {
        long n=nums.length;
        long front=0,back=0;
        long a=1,b=n,c=0,temp=0,sum=0;
        int index=0;
        long min=Long.MAX_VALUE;
        for(int i=0;i<n;i++)
        {
            sum=sum+nums[i];
        }
        for(int i=0;i<n;i++)
        {
            temp=nums[i]+temp;
            front=temp/a;
            back=sum-temp;
            if(b==1)back=0;
            else
            back=back/(b-1);
           // sum=0;
            c=Math.abs(front-back);
            if(min>c)
            {
                index=i;
                min=c;
            }
            a++;
            b--;
        }
        return index;
    }
}