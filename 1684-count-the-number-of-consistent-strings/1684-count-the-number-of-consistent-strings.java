class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        int n=words.length;
        HashSet<Character>set=new HashSet<>();
        for(char ch:allowed.toCharArray())
        set.add(ch);
        int count=0;
        for(String s:words)
        {
            boolean flag=true;
            for(int i=0;i<s.length();i++)
            {
                char ch=s.charAt(i);
                if(!set.contains(ch))
                {
                    flag=false;
                    break;
                }
            }
            if(flag)
            count++;
        }
        return count;
    }
}