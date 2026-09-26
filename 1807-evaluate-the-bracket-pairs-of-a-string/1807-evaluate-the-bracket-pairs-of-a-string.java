class Solution {
    public String evaluate(String s, List<List<String>> knowledge) {
        HashMap<String,String>map=new HashMap<>();
        int n=knowledge.size();
        for(int i=0;i<n;i++)
        {
            String s1=knowledge.get(i).get(0);
            String s2=knowledge.get(i).get(1);
            map.put(s1,s2);
        }
        StringBuilder sb=new StringBuilder();
        int i=0;
        while(i<s.length())
        {
            char ch=s.charAt(i);
            if(ch=='(')
            {
                int close=s.indexOf(')',i);
                String s1=s.substring(i+1,close);
                if(map.containsKey(s1))
                sb.append(map.get(s1));
                else
                sb.append("?");
                i=close+1;
            }
            else
            {
                sb.append(ch);
                i++;
            }
        }
        return sb.toString();
    }
}