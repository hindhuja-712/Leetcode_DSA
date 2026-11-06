class Solution {
    public int countSymmetricIntegers(int low, int high) {
        int count=0;
        for(int i=low;i<=high;i++)
        {
            int temp=i;
            int digit=0;
            int c=0;
            int lsum=0,rsum=0;
            while(temp>0)
            {
                digit++;
                temp/=10;
            }
            if(digit%2!=0)continue;
            int a=digit/2;
            temp=i;
            while(temp>0&&c<a)
            {
                lsum=lsum+temp%10;
                c++;
                temp/=10;
            }
            c=0;
            while(temp>0&&c<a)
            {
                rsum=rsum+temp%10;
                c++;
                temp/=10;
            }
            if(lsum==rsum)
            {
                count++;
            }
        }
        return count;
    }
}