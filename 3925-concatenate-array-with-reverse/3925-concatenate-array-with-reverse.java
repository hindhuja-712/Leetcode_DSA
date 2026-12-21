class Solution {
    public int[] concatWithReverse(int[] nums) {
        int n=nums.length;
        int k=0;
        int [] arr=new int[n+n];
        for(int i=0;i<n;i++)
        arr[k++]=nums[i];
        for(int i=n-1;i>=0;i--)
        arr[k++]=nums[i];
        return arr;
    }
}