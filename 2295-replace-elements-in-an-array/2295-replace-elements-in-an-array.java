class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
       int n=nums.length;
       int rows=operations.length;
       //int col=operations[0].length;
       HashMap<Integer,Integer>map=new HashMap<>();
       for(int i=rows-1;i>=0;i--)
       {
        map.put(operations[i][0],map.getOrDefault(operations[i][1],operations[i][1]));
       }
       for(int i=0;i<n;i++)
       {
         if(map.containsKey(nums[i]))
         {
            nums[i]=map.get(nums[i]);
         }
       }
       return nums;
    }
}