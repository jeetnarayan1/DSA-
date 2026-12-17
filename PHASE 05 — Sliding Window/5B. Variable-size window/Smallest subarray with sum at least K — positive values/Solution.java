class Solution {
    public int minSubArrayLen(int x, int[] arr) {
        int n = arr.length;
        int ans = Integer.MAX_VALUE;
        int sum = 0;
        int i = 0;
        for(int j = 0; j < n; j++){
            sum += arr[j];
            
            while(sum >= x){
                ans = Math.min(ans,j - i + 1);
                sum -= arr[i];
                i++;
            }
        }
        if(ans == Integer.MAX_VALUE) return 0;
        return ans;
    }
}