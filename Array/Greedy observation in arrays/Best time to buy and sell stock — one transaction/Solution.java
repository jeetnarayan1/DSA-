class Solution {
    public int maxProfit(int[] arr) {
        // Code here
        int n = arr.length;
        int maxProfit = 0;
        
        int minPrice = arr[0];
        
        for(int i = 1; i < n; i++){
            if(arr[i] < minPrice) minPrice = arr[i];
            else {
                maxProfit = Math.max(maxProfit,arr[i] - minPrice);
            }
        }
        return maxProfit;
    }
} 