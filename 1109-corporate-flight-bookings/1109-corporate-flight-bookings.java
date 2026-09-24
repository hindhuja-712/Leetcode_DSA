class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int [] arr=new int[n+1];
        for(int[]book:bookings)
        {
            int from=book[0];
            int to=book[1];
            int num=book[2];
            arr[from-1]+=num;
            arr[to]-=num;
        }
        int [] pass=new int[n];
        int curr=0;
        for(int i=0;i<n;i++)
        {
            curr+=arr[i];
            pass[i]=curr;
        }
    return pass;
    }
}