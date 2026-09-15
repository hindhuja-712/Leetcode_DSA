class Solution {
    public int distinctAverages(int[] nums) {
        int n=nums.length;
        double [] arr=new double[n/2];
        int k=0;
        List<Integer>list=new ArrayList<>();
        for(int num:nums)
        list.add(num);
        int a=list.size()-1;
        while(a>0)
        {
            int min=Integer.MAX_VALUE,max=Integer.MIN_VALUE;
            for(int i=0;i<list.size();i++)
            {
                max=Math.max(list.get(i),max);
                min=Math.min(list.get(i),min);
            }
            double avg=(max+min)/2.0;
            list.remove(Integer.valueOf(max));
            list.remove(Integer.valueOf(min));
            arr[k++]=avg;
            a=a-2;
        }
        HashSet<Double>set=new HashSet<>();
        for(int i=0;i<arr.length;i++)
        {
            set.add(arr[i]);
        }
        return set.size();
    }
}