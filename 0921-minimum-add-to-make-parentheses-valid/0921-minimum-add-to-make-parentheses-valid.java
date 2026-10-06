class Solution {
    public int minAddToMakeValid(String s) {
        Stack<Character>stk=new Stack<>();
        int n=s.length();
        int count=0;
        for(int i=0;i<n;i++)
        {
            char ch=s.charAt(i);
            if(ch==')')
            {
                if(stk.isEmpty())
                {
                    count++;
                }
                else if(!stk.isEmpty())
                {
                    char a=stk.pop();
                    if(a==')')count++;
                    else if(a=='(')count--;
                }
            }
            else if(ch=='(')
            {
              stk.push(ch);
              count++;
            }
        }
        return stk.size()==n?n:count;
    }
}