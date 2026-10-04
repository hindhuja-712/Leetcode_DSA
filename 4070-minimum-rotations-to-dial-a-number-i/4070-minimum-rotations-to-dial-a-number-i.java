class Solution {
    public int minRotations(String s) {
       int curr=0;
       int ans=0;
        for(char ch:s.toCharArray())
        {
            int digit=ch-'0';
            int diff=Math.abs(curr-digit);
            ans+=Math.min(10-diff,diff);
            curr=digit;
        }
        return ans;
    }
}