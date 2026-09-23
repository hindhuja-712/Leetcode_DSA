class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int n=trips.length;
        int [] pass=new int[1001];
        for(int [] trip:trips)
        {
            int num=trip[0];
            int from=trip[1];
            int to=trip[2];
            pass[from]+=num;
            pass[to]-=num;
        }
        int cur=0;
        for(int i=0;i<1001;i++)
        {
            cur=cur+pass[i];
            if(cur>capacity)
            return false;
        }
        return true;
    }
}