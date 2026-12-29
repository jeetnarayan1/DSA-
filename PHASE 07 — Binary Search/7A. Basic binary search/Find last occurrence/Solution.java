class Solution{
    public int last(int[] arr,int k){
        int n = arr.length;
        int indx = -1;
        int low = 0;
        int high = n - 1;

        while(low <= high){
            int mid = low + (high - low)/2;

            if(arr[mid] < k) low = mid + 1;
            else if(arr[mid] > k) high = mid - 1;
            else {
                indx = mid;
                low = mid + 1;
            }
        }
        return indx;
    }
}