class Solution {
    public int maximumPopulation(int[][] logs) {
        int n=logs.length;
        int [] count=new int[101];
        for(int i=0;i<n;i++)
        {
            for(int j=logs[i][0];j<logs[i][1];j++)
            {
                count[j-1950]++;
            }
        }
        int max=0;
        int ans=1950;
        for(int i=0;i<count.length;i++)
        {
            if(max<count[i])
            {
                ans=i+1950;
                max=count[i];
            }
        }
        return ans;
    }
}