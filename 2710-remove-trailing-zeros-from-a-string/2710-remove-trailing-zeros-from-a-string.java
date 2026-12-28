class Solution {
    public String removeTrailingZeros(String num) {
        int n=num.length();
        boolean flag=true;
        StringBuilder sb=new StringBuilder(num);
        for(int i=n-1;i>=0;i--)
        {
            char ch=num.charAt(i);
            if(ch=='0'&&flag==true)
            {
                sb.deleteCharAt(i);
            }
            else if(ch!='0')
            flag=false;
        }
        return sb.toString();
    }
}