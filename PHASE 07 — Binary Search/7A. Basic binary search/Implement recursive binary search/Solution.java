class Solution {
    public int search(int[] nums, int target) {
        return binarySearch(nums,target,0,nums.length-1);
    }
    public int binarySearch(int[] arr,int k,int low,int high){
        if(low > high) return -1;
        int mid = low + (high - low)/2;

        if(arr[mid] == k) return mid;
        else if(arr[mid] < k) return binarySearch(arr,k,mid + 1,high);
        else return binarySearch(arr,k,low,mid-1);

    }
}