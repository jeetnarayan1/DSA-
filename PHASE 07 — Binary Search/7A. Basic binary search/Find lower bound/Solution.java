class Solution {
    int lowerBound(int[] arr, int target) {
        // code here
        
        int n = arr.length;
        int indx = n;
        int low = 0, high = n - 1;
        while(low <= high){
            int mid = low + (high - low)/2;
            if(arr[mid] < target) low = mid + 1;
            else if(arr[mid] >= target){
                indx = mid;
                high = mid - 1;
            }
            
        }
        return indx;
    }
}