class Solution {
    public int maxWater(int arr[]) {
        
        int n = arr.length;
        if(n == 1) return 0;
        int left = 0, right = n-1;
        int maxAmount = 0;
        while(left < right){
            int diff = right - left;
            int amount = Math.min(arr[left] , arr[right]) * diff;
            
            maxAmount = Math.max(amount,maxAmount);
            if(arr[left] < arr[right]) left++;
            else right--;
        }
        return maxAmount;
    }
}