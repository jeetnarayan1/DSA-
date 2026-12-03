class Solution {
    public int findSubarray(int[] arr) {
        // code here
        int n = arr.length;
        int count = 0;
        for(int i = 0; i < n; i++){
            int sum = 0; 
            for(int j = i; j < n; j++){
                sum += arr[j];
                if(sum == 0) count++;
            }
        }
        return count;
    }
}

// same as sum with k , here k is 0 