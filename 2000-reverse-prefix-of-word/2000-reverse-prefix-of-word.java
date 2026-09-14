class Solution {
    public String reversePrefix(String word, char c) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<word.length();i++)
        {
            char ch=word.charAt(i);
            sb.append(ch);
            if(ch==c)
            {
              sb.reverse();
              sb.append(word.substring(i+1));
              break;
            }
        }
        //System.out.println(sb.toString());
        return sb.toString();
    }
}