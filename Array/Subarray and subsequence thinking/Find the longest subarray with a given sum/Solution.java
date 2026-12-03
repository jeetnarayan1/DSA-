class Solution {
    public int longestSubarray(int[] arr, int k) {
        // code here
        int n = arr.length;
        int maxLength = 0;
        
        for(int i = 0; i < n; i++){
            int currSum = 0;
            int length = 0;
            for(int j = i; j < n; j++){
                currSum += arr[j];
                if(currSum == k){
                    length = j - i + 1;
                    maxLength = Math.max(length,maxLength);
                }
            }
        }
        return maxLength;
    }
}