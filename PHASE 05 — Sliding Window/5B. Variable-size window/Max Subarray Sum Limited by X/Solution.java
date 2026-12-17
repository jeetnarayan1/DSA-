class Solution {
    public int maxSum(int[] arr, int x) {
        // code here
        int n = arr.length;
        int j = 0;
        int i = 0;
        int sum = 0;
        int res = 0;
        while(j < n){
            sum += arr[j];
            
            while(sum > x && i <= j){
                sum -= arr[i];
                i++;
            }
            res = Math.max(sum, res);
            j++;
        }
        return res;
    }
}