class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        HashMap<Character,Integer>map=new HashMap<>();
        for(int i=0;i<chars.length();i++)
        {
            char ch=chars.charAt(i);
            int temp=limits[i];
            map.put(ch,temp);
        }
        int count=0;
        for(int i=0;i<word.length();i++)
        {
            char ch=word.charAt(i);
            if(map.containsKey(ch))
            {
                map.put(ch,map.get(ch)-1);
                count++;
                if(map.get(ch)==0)
                map.remove(ch);
            }
            
        }
        return count;
    }
}