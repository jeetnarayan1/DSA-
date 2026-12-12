import java.util.HashMap;
import java.util.Map;

class Solution {
    public int maxLen(int[] arr) {
        // code here
        Map<Integer,Integer> map = new HashMap<>();
        int res = 0;
        int currSum = 0;
        map.put(0,-1);
        for(int i = 0; i < arr.length; i++){
            currSum += (arr[i] == 0) ? -1 : 1;
            
            if(map.containsKey(currSum)){
                int len = i - map.get(currSum);
                res = Math.max(res,len);
            }
            map.putIfAbsent(currSum , i);
        }
        return res;
    }
}