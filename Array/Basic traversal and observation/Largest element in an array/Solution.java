class Solution {
    public static int largest(int[] arr) {
        // code here
        
        int n = arr.length;
        if(n == 1) return arr[0];
        int largest = arr[0];
        for(int i = 1; i < n; i++){
            largest = arr[i] > largest ? arr[i] : largest;
        }
        return largest;
    }
}
