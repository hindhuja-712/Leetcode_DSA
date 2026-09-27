class Solution {
    public List<String> findAndReplacePattern(String[] words, String pattern) {
        ArrayList<String>list=new ArrayList<>();
        for(int j=0;j<words.length;j++)
        {
            String s=words[j];
            HashMap<Character,Character>map1=new HashMap<>();
            HashMap<Character,Character>map2=new HashMap<>();
            boolean flag=true;
            boolean flag1=true;
            for(int i=0;i<s.length();i++)
            {
                char ch=s.charAt(i);
                char ch1=pattern.charAt(i);
                if(map1.containsKey(ch))
                {
                   if(ch1!=map1.get(ch))
                   {
                    flag=false;
                    break;
                   }
                }
                else
                map1.put(ch,ch1);
                if(map2.containsKey(ch1))
                {
                    if(ch!=map2.get(ch1))
                   {
                    flag1=false;
                    break;
                   }
                }
                else
                map2.put(ch1,ch);
            }
            if(flag!=false&&flag1!=false)
            list.add(s);
        }
        return list;
    }
}