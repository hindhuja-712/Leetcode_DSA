class Solution {
    public int maxProduct(String[] words) {
        int n=words.length;
        int max=0;
        for(int i=0;i<n;i++)
        {
            boolean [] bool=new boolean[26];
            boolean b=false;
            for(char ch:words[i].toCharArray())
            bool[ch-'a']=true;
            for(int j=i+1;j<n;j++)
            {
                 b=false;
                for(char c:words[j].toCharArray())
                {
                    if(bool[c-'a'])
                    {
                        b=true;
                        break;
                    }
                }
                if(!b)
               {
                  int pro=words[i].length()*words[j].length();
                  max=Math.max(max,pro);
               }
            }
        }
        return max;
    }
}