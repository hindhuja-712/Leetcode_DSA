class Solution {
    public int[] findThePrefixCommonArray(int[] A, int[] B) {
        int n=A.length;
        Set<Integer>set1=new HashSet<>();
        Set<Integer>set2=new HashSet<>();
        int count=0;
        int [] arr=new int[n];
        for(int i=0;i<n;i++)
        {
            set1.add(A[i]);
            set2.add(B[i]);
            if(set1.contains(B[i]))
            {
                count++;
            }
            if(A[i]!=B[i]&&set2.contains(A[i]))
            {
                count++;
            }
            arr[i]=count;
        }
        return arr;
    }
}