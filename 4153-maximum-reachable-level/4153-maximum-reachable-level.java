
class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        int r=0;
        while(x<100)
        {
           if(x<70)r=fastRate;
           else r=slowRate;
           if(t<r)break;
           t-=r;
           x++; 
        }
        return x;
    }
}