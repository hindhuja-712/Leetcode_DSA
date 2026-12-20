class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n=s.length();
        int n1=words.length;
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<n1;i++)
        {
            sb.append(words[i]);
            if(sb.toString().equals(s))
            return true;
        }
        return false;
    }
}