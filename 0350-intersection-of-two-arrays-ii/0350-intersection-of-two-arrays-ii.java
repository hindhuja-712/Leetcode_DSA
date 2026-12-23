class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        int n=nums1.length;
        int n1=nums2.length;
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        int i=0,j=0;
        List<Integer>list=new ArrayList<>();
        while(i<n&&j<n1)
        {
            if(nums1[i]==nums2[j])
            {
                list.add(nums1[i]);
                i++;
                j++;
            }
            else if(nums1[i]<nums2[j])
            i++;
            else
            j++;
        }
        int len=list.size();
        int [] arr=new int[len];
        for(int k=0;k<len;k++)
        arr[k]=list.get(k);
        return arr;
    }
}