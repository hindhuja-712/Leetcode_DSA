class Solution {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int sum=0,j=0,min=Integer.MAX_VALUE;
        // for(int i=0;i<nums.size();i++)
        // {
        //     j++;
        //     sum=sum+nums.get(i);
        //     if(j>=l&&j<=r)
        //     {
        //         if(sum>0&&sum<min)
        //         {
        //             min=sum;
        //             sum=0;
        //         }
        //     }
        // }
        // return min==Integer.MAX_VALUE?-1:min;
        for(int i=0;i<nums.size();i++)
        {
            sum=0;
            for(int k=i;k<nums.size();k++)
            {
                int len=k-i+1;
                sum=sum+nums.get(k);
                if(len>=l&&len<=r)
                {
                    if(sum>0&&sum<min)
                    {
                        min=sum;
                    }
                }
            }
        }
        return min==Integer.MAX_VALUE?-1:min;
    }
}