class Solution {
    public int maxFreqSum(String s) {
        String vow="aeiou";
        int n=s.length();
        HashMap<Character,Integer>vowmap=new HashMap<>();
        HashMap<Character,Integer>conmap=new HashMap<>();
        for(int i=0;i<n;i++)
        {
           char ch=s.charAt(i);
           if(vow.indexOf(ch)!=-1)
             vowmap.put(ch,vowmap.getOrDefault(ch,0)+1);
           else
            conmap.put(ch,conmap.getOrDefault(ch,0)+1);
        }
        int vmax=0,cmax=0;
        for(char num:vowmap.keySet())
        vmax=Math.max(vmax,vowmap.get(num));
        for(char num:conmap.keySet())
        cmax=Math.max(cmax,conmap.get(num));
        return cmax+vmax;
    }
}