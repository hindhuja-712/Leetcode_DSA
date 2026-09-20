class Solution {
    public String finalString(String s) {
        StringBuilder sb=new StringBuilder();
        int n=s.length();
        for(int j=0;j<n;j++)
        {
            char ch=s.charAt(j);
            if(ch!='i')
            sb.append(ch);
            else 
            {
              sb.reverse();
            }
        }
    return sb.toString();
    }
}