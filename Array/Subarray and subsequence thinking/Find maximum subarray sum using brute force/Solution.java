class Solution {
    int maxSubarraySum(int[] arr) {
        // Code here
        int n = arr.length;
        int maxSum = arr[0];
        for(int i = 0; i < n; i++){
            int currSum = 0;
            for(int j = i; j < n; j++){
                currSum += arr[j];
                
                maxSum = Math.max(currSum,maxSum);
            }
        }
        return maxSum;
    }
}

