/*class Solution {
    public boolean findTriplets(int[] arr) {
        // code here
        int n = arr.length;
        for(int i = 0; i < n; i++){
            HashSet<Integer> set = new HashSet<>();
            for(int j = i+1; j < n; j++){
                int target = -(arr[i] + arr[j]);
                if(set.contains(target)) return true;
                set.add(arr[j]);
            }
        }
        return false;
    }
}*/

import java.util.Arrays;

class Solution {
    public boolean findTriplets(int[] arr) {
        // code here
        int n = arr.length;
        Arrays.sort(arr);
        for(int i = 0; i < n-2; i++){
            int j = i+1;
            int k = n - 1;
            while(j < k){
                int sum = arr[i] + arr[j] + arr[k];
                if(sum == 0) return true;
                else if(sum < 0) j++;
                else k--;
            }
        }
        return false;
    }
}