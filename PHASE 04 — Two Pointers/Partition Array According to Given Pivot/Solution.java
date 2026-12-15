class Solution {
    public int[] pivotArray(int[] arr, int pivot) {
        int n = arr.length;
        int[] ans = new int[n];

        int left = 0;
        int right = n-1;
        int i = 0;
        int j = n-1;
        while(i < n && j >= 0){
            if(arr[i] < pivot) ans[left++] = arr[i];
            if(arr[j] > pivot) ans[right--] = arr[j];
            i++;
            j--;
        }
        while(left <= right){
            ans[left++] = pivot;
        }
        return ans;
    }
}