class Solution {
    public int cntSubarrays(int[] arr, int k) {
        // code here
        int n = arr.length;
        int cnt = 0;
        for(int i = 0; i < n; i++){
            int curSum = 0;
            for(int j = i; j < n; j++){
                curSum += arr[j];
                if(curSum == k) cnt++;
            }
            
        }
        return cnt;
    }
}
