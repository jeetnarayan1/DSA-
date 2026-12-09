import java.util.Arrays;

class Solution {
    public int findSmallest(int[] arr) {
        // code here
        Arrays.sort(arr);
        int n = arr.length;
        int ans = 1;
        for(int i = 0; i < n; i++){
            if(arr[i] > ans) return ans;
            else ans += arr[i];
        }
        return ans;
    }
}