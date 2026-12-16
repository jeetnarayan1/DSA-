import java.util.HashMap;

class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        int n = nums.length;
        long maxSum = 0;
        long currentSum = 0;
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < k; i++) {
            currentSum += nums[i];
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        if (map.size() == k) {
            maxSum = currentSum;
        }

        for (int i = k; i < n; i++) {
 
            currentSum += nums[i];
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);


            int outElem = nums[i - k];
            currentSum -= outElem;
            map.put(outElem, map.get(outElem) - 1);
            if (map.get(outElem) == 0) {
                map.remove(outElem);
            }


            if (map.size() == k) {
                maxSum = Math.max(maxSum, currentSum);
            }
        }

        return maxSum;
    }
}