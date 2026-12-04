class Solution { 
    public int maxSubarraySum(int[] arr) {
        // Code here
        int n = arr.length;
        int maxEnding = 0;
        int res = arr[0];
        for(int i = 0; i < n; i++){
            if(maxEnding + arr[i] < arr[i]){
                maxEnding = arr[i];
            }
            else maxEnding += arr[i];
            res = Math.max(maxEnding , res);
        }
        return res;
    }
}