class Solution {
    public int maxOnes(int arr[], int k) {
        // code here
        int n = arr.length;
        int l = 0, r = 0;
        int maxLen = 0;
        int allowedZero = 0;
        while(r < n){
            if(arr[r] == 0) allowedZero++;
            
            if(allowedZero > k){
                if(arr[l] == 0) allowedZero--;
                l++;
            }
            if(allowedZero <= k) maxLen = Math.max(maxLen,r - l +1);
            r++;
        }
        return maxLen;
    }
}