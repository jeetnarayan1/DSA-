class Solution {
    int maxProduct(int[] arr) {
        // code here
        int n = arr.length;

        int maxProd = arr[0];
        int curMax = arr[0];
        int curMin = arr[0];
        
        for(int i = 1; i < n; i++){
            int temp = Math.max(arr[i],Math.max(arr[i] * curMax, arr[i] * curMin));
            
            curMin = Math.min(arr[i],Math.min(arr[i] * curMax,arr[i] * curMin));
            
            curMax = temp;
            
            maxProd = Math.max(maxProd, curMax);
        }
        return maxProd;
    }
}