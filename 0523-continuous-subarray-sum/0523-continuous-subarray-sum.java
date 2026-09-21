class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        int n=nums.length;
        int sum=0;
        int[]arr=new int[n];
        HashMap<Integer,Integer>map=new HashMap<>();
        map.put(0,-1);
        for(int i=0;i<n;i++)
        {
            sum=sum+nums[i];
            arr[i]=sum;
            int rem=arr[i]%k;
            if(map.containsKey(rem))
            {
                int pre=map.get(rem);
                if(i-pre>=2)
                return true;
            }
            else
            map.put(rem,i);
        }
        return false;

    }
}