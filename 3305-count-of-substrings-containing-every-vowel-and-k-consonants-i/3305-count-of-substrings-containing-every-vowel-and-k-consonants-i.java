class Solution {
    public int countOfSubstrings(String word, int ki) {
        int n=word.length();
        int count=0;
        for(int k=0;k<n;k++)
        {
           int a=0,e=0,i=0,u=0,o=0,c=0;
           //count=0;
        for(int j=k;j<n;j++)
        {
            char ch=word.charAt(j);
            if(ch=='a')a++;
            else if(ch=='e')e++;
            else if(ch=='i')i++;
            else if(ch=='o')o++;
            else if(ch=='u')u++;
            else c++;
            if(a>0&&e>0&&i>0&&o>0&&u>0&&c==ki)
            count++;
        }
        }
        return count;
    }
}