class Solution {
    public String removeDigit(String number, char digit) {
        int d=digit-'0';
        String prev=" ";
        for(int i=0;i<number.length();i++)
        {
            char ch=number.charAt(i);
            if(ch-'0'==d)
            {
              StringBuilder sb=new StringBuilder(number);
              sb.deleteCharAt(i);
              String s=sb.toString();
              if(prev.equals("")||prev.compareTo(s)<0)
              {
                prev=s;
              }
            }
        }
        return prev;
    }
}