class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int[] ans = new int[n];

        for(int[] seat : bookings){
            int first = seat[0] - 1,last = seat[1] - 1,seats = seat[2];

            ans[first]  += seats;
            if(last < n - 1) ans[last + 1] -= seats;
        }

        for(int i = 1; i < n; i++){
            ans[i] += ans[i-1];
        }
        return ans;
    }
}