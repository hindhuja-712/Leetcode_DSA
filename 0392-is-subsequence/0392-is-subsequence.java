class Solution {
    public boolean isSubsequence(String s, String t) {
        int n1=s.length();
        int n2=t.length();
        int t1=0;
        for(int i=0;i<n1;i++)
        {
            char ch=s.charAt(i);
            boolean flag=false;
            for(int j=t1;j<n2;j++)
            {
                char c=t.charAt(j);
                if(ch==c)
                {
                    t1=j+1;
                    flag=true;
                    break;
                }
            }
            if(!flag)
            return false;
        }
        return true;
    }
}