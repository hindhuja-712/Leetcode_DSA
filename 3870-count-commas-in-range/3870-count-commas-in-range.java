class Solution {
    public int countCommas(int n) {
        if(n<=999)
        return 0;
        int count=0;
        for(int i=1000;i<=n;i++)
        {
            int temp=i;
            int digit=0;
            while(temp>0)
            {
                digit++;
                temp/=10;
            }
            count=count+((digit-1)/3);
        }
        return count;
    }
}