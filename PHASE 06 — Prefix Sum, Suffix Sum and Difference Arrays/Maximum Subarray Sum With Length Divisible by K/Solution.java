class Solution {
    public long maxSubarraySum(int[] arr, int k) {
        int n = arr.length;
        long currWindowSum = 0;


        for (int i = 0; i < k; i++) {
            currWindowSum += arr[i];
        }
        long[] subarraySum = new long[n];
        subarraySum[k - 1] = currWindowSum;
        long maxSum = currWindowSum;

        for (int i = k; i < n; i++) {
            currWindowSum += arr[i] - arr[i - k];
            
            
            subarraySum[i] = Math.max(currWindowSum, currWindowSum + subarraySum[i - k]);
            
            maxSum = Math.max(maxSum, subarraySum[i]);
        }

        return maxSum;
    }
}