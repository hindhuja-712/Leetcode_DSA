class Solution {
    public int romanToInt(String s) {
        HashMap<Character,Integer>map=new HashMap<>();
        map.put('I',1);
        map.put('V',5);
        map.put('X',10);
        map.put('L',50);
        map.put('C',100);
        map.put('D',500);
        map.put('M',1000);
        char prev='M';
        int res=0;
        for(char ch:s.toCharArray())
        {
            if(map.get(prev)>=map.get(ch))
            {
                res=res+map.get(ch);
            }
            else
            {
                res=res+(map.get(ch)-map.get(prev));
                res=res-(map.get(prev));
            }
            prev=ch;
        }
        return res;
    }
}