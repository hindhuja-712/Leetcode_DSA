class Solution {
    public String replaceWords(List<String> d, String san) {
        HashMap<String,String>map=new HashMap<>();
        HashSet<String>set=new HashSet<>();
        for(String s:d)
        set.add(s);
        String [] arr=san.split(" ");
        for(int i=0;i<arr.length;i++)
        {
           String s=arr[i];
           String hin=s;
           for(int j=0;j<d.size();j++)
           {
              String r=d.get(j);
              if(s.length()>=r.length()){
              String sw=s.substring(0,r.length());
              if(set.contains(sw)&&r.length()<hin.length())
              {
                hin=sw;
              }
              }
           }
           if(!hin.equals(s))
           map.put(s,hin);
        }
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<arr.length;i++)
        {
            if(i>0)
            sb.append(" ");
            String st=arr[i];
            if(map.containsKey(st))
            sb.append(map.get(st));
            else
            sb.append(st);
        }
        return sb.toString();
    }
}