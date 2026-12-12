import java.util.HashMap;
import java.util.Map;

class Solution {
    public int cntSubarrays(int[] arr, int k) {
        // code here
        Map<Integer,Integer> map = new HashMap<>();
        int res = 0;
        int currSum = 0;
        map.put(0,1);
        for(int ele : arr){
            
            currSum += ele;
            if(map.containsKey(currSum - k)) 
                res += map.get(currSum-k);
            map.put(currSum,map.getOrDefault(currSum,0) + 1);
        }
        return res;
    }
}