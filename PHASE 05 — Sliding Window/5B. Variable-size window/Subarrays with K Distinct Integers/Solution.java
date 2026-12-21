class Solution {
    public int exactlyK(int arr[], int k) {
        // code here
        return number(arr,k) - number(arr,k-1);
    }
    public int number(int arr[], int k){
        if (k < 0) return 0;
        int n = arr.length;
        int[] freq = new int[n + 1]; 
        int numOfSub = 0;
        int j = 0;

        for (int i = 0; i < n; i++) {
            if (freq[arr[i]] == 0) k--;
            freq[arr[i]]++;

            while (k < 0) {
                freq[arr[j]]--;
                if (freq[arr[j]] == 0) k++;
                j++;
            }
            numOfSub += (i - j + 1);
        }
        return numOfSub;     
    }
}