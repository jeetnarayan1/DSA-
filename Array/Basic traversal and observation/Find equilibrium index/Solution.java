class Solution {
    public static int findEquilibrium(int arr[]) {
        // code here
        
        int n = arr.length;
        
        int prefSum = 0, total = 0;
        
        for(int ele : arr) total += ele;
        
        for(int i = 0; i < n; i++){
            int sufSum = total - prefSum - arr[i];
            
            if(prefSum == sufSum) return i;
            
            prefSum += arr[i];
        }
        return -1;
    }
}
