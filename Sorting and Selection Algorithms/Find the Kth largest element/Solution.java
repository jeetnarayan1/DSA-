class Solution {
    public int kthLargest(int[] arr, int k) {
        // Code here
        int n = arr.length;
        for (int i = 0; i < k; i++) {
            int maxi = i;
            for (int j = i; j < n; j++) {
                if (arr[j] > arr[maxi]) maxi = j;
            }
            int temp = arr[maxi];
            arr[maxi] = arr[i];
            arr[i] = temp;
        }
        return arr[k - 1];
    }
}