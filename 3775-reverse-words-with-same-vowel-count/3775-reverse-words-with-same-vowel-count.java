class Solution {
    public String reverseWords(String s) {
      StringBuilder sb=new StringBuilder();
      String [] arr=s.split(" ");
      String san=arr[0];
      sb.append(san);
      sb.append(" ");
      String vowel="aeiou";
      int count=0;
      for(int i=0;i<san.length();i++)
      {
        char ch=san.charAt(i);
        if(vowel.indexOf(ch)!=-1)
        count++;
      }

      int c=0;
      for(int i=1;i<arr.length;i++)
      {
        String ss=arr[i];
        c=0;
        for(char ch:ss.toCharArray())
        {
            if(vowel.indexOf(ch)!=-1)
            c++;
        }
        if(c==count)
        {
            StringBuilder z=new StringBuilder(ss);
            z.reverse();
            sb.append(z);
            sb.append(" ");
        }
        else
        {
            sb.append(ss);
            sb.append(" ");
        }
      }  
      return sb.toString().trim();
    }
}