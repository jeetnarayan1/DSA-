class Solution {
    public int maxSubarraySum(int[] arr, int k) {
        // Code here
        int n = arr.length;
        int i = 0;
        int j = 0;
        int sum = 0;
        int maxSum = Integer.MIN_VALUE;
        while(j < n){
            sum += arr[j];
            int len = j - i + 1;

            if (len == k) {
                maxSum = Math.max(sum, maxSum);
                sum -= arr[i];
                i++;
            }
            j++;
        }
        return maxSum;
    }
}