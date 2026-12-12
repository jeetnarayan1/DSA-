import java.util.HashMap;
import java.util.Map;

class Solution {
    public int findSubarray(int[] arr) {
        // code here
        Map<Integer,Integer> map = new HashMap<>();
        int prefixSum = 0;
        int res = 0;
        map.put(0,1);
        for(int ele : arr){
            prefixSum += ele;
            if(map.containsKey(prefixSum - 0)){
                res += map.get(prefixSum - 0);
            }
            map.put(prefixSum,map.getOrDefault(prefixSum ,0) + 1);
        }
        return res;
    }
}