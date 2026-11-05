class Solution {
    public int totalMoney(int n) {
        int count=0;
        int a=1,sum=0;
        int j=1;
        for(int i=1;i<=n;i++)
        {
            count++;
            sum=sum+j;
            j++;
            if(count%7==0)
            {
                j=a+1;
                a=j;
            }
            //j++;
        }
        return sum;
    }
}