class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        HashMap<String,Integer>map=new HashMap<>();
        for(int i=0;i<words.length;i++)
        map.put(words[i],map.getOrDefault(words[i],0)+1);
        String[]unique=map.keySet().toArray(new String[0]);
        Arrays.sort(unique,(a,b)->{
            if(!map.get(a).equals(map.get(b)))
            return map.get(b)-map.get(a);
            return a.compareTo(b);
        });
        ArrayList<String>list=new ArrayList<>();
        for(int i=0;i<k;i++)
        {
            list.add(unique[i]);
        }
        return list;
    }
}