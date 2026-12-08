class Solution {
    public int kthSmallest(int[] arr, int k) {
        // Code here
        int n = arr.length;
        for(int i = 0; i < k; i++){
            int mini = i;
            for(int j = i; j < n; j++){
                if(arr[j] < arr[mini]) mini = j;
            }
            int temp = arr[mini];
            arr[mini] = arr[i];
            arr[i] = temp;
        }
        return arr[k-1];
    }
    
}
