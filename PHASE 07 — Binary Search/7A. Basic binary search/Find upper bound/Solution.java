class Solution {
    int upperBound(int[] arr, int target) {
        // code here
        int n = arr.length;
        int res = n;
        int low = 0, high = n - 1;
        while(low <= high){
            int mid = low + (high - low)/2;
            if(arr[mid] > target){
                res = mid;
                high = mid - 1;
            }
            else low = mid + 1;
        }
        return res;
    }
}
