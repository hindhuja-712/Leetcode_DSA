class Solution {
    public char kthCharacter(int k) {
        String word="a";
        while(word.length()<k)
        {
            StringBuilder sb=new StringBuilder();
            for(int i=0;i<word.length();i++)
            {
                char ch=word.charAt(i);
                sb.append(ch=='z'?'a':(char)(ch+1));
            }
            word+=sb.toString();
        }
        return word.charAt(k-1);
    }
}