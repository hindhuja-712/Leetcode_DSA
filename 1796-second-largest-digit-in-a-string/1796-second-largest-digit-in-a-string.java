class Solution {
    public int secondHighest(String s) {
        int count=0;
        char max1='0';
        char max2='0';
        boolean flag=true;
        HashSet<Character>set=new HashSet<>();
        for(char ch:s.toCharArray())
        set.add(ch);
        for(char ch:set)
        {
            if(ch>='0'&&ch<='9')
            {
                flag=false;
                if(max1<ch)
                {
                    max2=max1;
                    max1=ch;
                }
                else if(max2<ch&&ch!=max1)
                {
                    max2=ch;
                }
                count++;
            }
        }
        if(flag||count==1)
        {
            return -1;
        }
        return max2-'0';
    }
}