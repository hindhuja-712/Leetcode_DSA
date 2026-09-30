class Solution {
    public String compressedString(String word) {
        int n=word.length();
        StringBuilder sb=new StringBuilder();
        int i=0;
        while(i<n)
        {
            char ch=word.charAt(i);
            int count=0;
            while(i<n&&ch==word.charAt(i))
            {
                count++;
                i++;
            }
            while(count>9)
            {
               sb.append("9");
               sb.append(ch);
               count=count-9;
            }
            if(count>0)
            {
                sb.append(String.valueOf(count));
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}