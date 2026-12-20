class Solution {
    public int numberOfSubarrays(int[] arr, int target) {
        // code here
        return number(arr,target) - number(arr,target-1);
    }
    static int number(int[] arr, int k) {
        if(k < 0) return 0;
        int n = arr.length;
        int currSum = 0;
        int noOfSum = 0;
        int j = 0;
        for(int i = 0; i < n; i++){
            
            while(j < n && currSum + arr[j] <= k){
                currSum += arr[j];
                j++;
            }
            noOfSum += (j - i);
            currSum -= arr[i];
        }
        return noOfSum;
    }
}