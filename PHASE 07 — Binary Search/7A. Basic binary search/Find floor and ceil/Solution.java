class Solution {
    public int findFloor(int[] arr, int x) {
        // code here
        int n = arr.length;
        int low = 0,hi = n-1;
        int indx = -1;
        while(low <= hi){
            int mid = low + (hi - low)/2;
            if(arr[mid] > x) hi = mid -1;
            else if(arr[mid] <= x){
                indx = mid;
                low = mid + 1;
            }
        }
        return indx;
    }
    public int findCeil(int[] arr, int x) {
        // code here
        int n = arr.length;
        int lo = 0;
        int hi = n - 1;
        int indx = -1;
        while(lo <= hi){
            int mid = lo + (hi - lo)/2;
            if(x > arr[mid]) lo = mid + 1;
            else if(x <= arr[mid]){
                indx = mid;
                hi = mid - 1;
            }
        }
        return indx;
    }
}