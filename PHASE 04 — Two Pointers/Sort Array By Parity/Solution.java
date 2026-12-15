class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int pointer = 0;
        int n = nums.length;
        
        for(int i = 0; i < n; i++){
            if(nums[i] % 2 == 0) {
                int temp = nums[i];
                nums[i] = nums[pointer];
                nums[pointer] = temp;
                pointer++;
            }
        }
        return nums;
    }
}