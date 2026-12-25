import java.util.HashMap;

class Solution {
    int maxLength(int arr[]) {
        // code here
        int n = arr.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        
        int currSum = 0;
        int maxLen = 0;
        map.put(0,-1);
        for(int i = 0; i < n; i++){
            currSum += arr[i];
            
            if(map.containsKey(currSum)) {
                maxLen = Math.max(maxLen,i - map.get(currSum));
            }
            if(!map.containsKey(currSum)) map.put(currSum,i);
        }
        return maxLen;
    }
}