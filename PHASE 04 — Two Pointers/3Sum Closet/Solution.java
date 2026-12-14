import java.util.Arrays;

class Solution {
    public int closest3Sum(int[] arr, int target) {
        // code here
        int n = arr.length;
        Arrays.sort(arr);
        int maxSum = Integer.MIN_VALUE;
        int minDiff = Integer.MAX_VALUE;
        for(int i = 0; i < n-2; i++){
            int j = i + 1;
            int k = n - 1;
            while(j < k){
                int sum = arr[i] + arr[j] + arr[k];
                int diff = Math.abs(target - sum);
                if (diff < minDiff) {
                    minDiff = diff;
                    maxSum = sum; 
                } else if (diff == minDiff) {
                    maxSum = Math.max(sum, maxSum);
                }
                if(sum < target) j++;
                else if(sum > target) k--;
                else return target;
            }
        }
        return maxSum;
    }
}