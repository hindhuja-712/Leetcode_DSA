class Solution {
    public int countWords(String[] words1, String[] words2) {
        HashMap<String,Integer>map1=new HashMap<>();
        HashMap<String,Integer>map2=new HashMap<>();
        for(int i=0;i<words1.length;i++)
        map1.put(words1[i],map1.getOrDefault(words1[i],0)+1);
        for(int i=0;i<words2.length;i++)
        map2.put(words2[i],map2.getOrDefault(words2[i],0)+1);
        int count=0;
        if(words1.length>=words2.length)
        {
            for(int i=0;i<words1.length;i++)
            {
                String hin=words1[i];
                if(map1.get(hin)==1)
                {
                    if(map2.containsKey(hin)&&map2.get(hin)==1)
                    count++;
                }
            }
        }
        else if(words2.length>words1.length)
        {
            for(int i=0;i<words2.length;i++)
            {
                String hin=words2[i];
                if(map2.get(hin)==1)
                {
                    if(map1.containsKey(hin)&&map1.get(hin)==1)
                    count++;
                }
            }
        }
    return count;
    }
}