class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        int i = 0,j = n-1;
        for(int index = n - 1; index >= 0; index--){
            if(Math.abs(nums[i]) > nums[j]){
                ans[index] = nums[i] * nums[i];
                i++;
            }
            else{
                ans[index] = nums[j] * nums[j];
                j--;
            }
        }
        return ans;
    }
}