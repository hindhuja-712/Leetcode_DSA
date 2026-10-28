class Solution {
    public int calculateScore(int a, int b) {
        int ao=0,bo=0;
        while(a>0)
        {
            if(a%2==1)
            ao++;
            a/=2;
        }
        while(b>0)
        {
            if(b%2==1)
            bo++;
            b/=2;
        }
        if(ao>=bo)
        {
            return ao*bo;
        }
        if(ao!=0)
        return bo/ao;
        return -1;
    }
}