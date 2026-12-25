import java.util.HashMap;
import java.util.Map;

class Solution {
    public int subarraysDivByK(int[] arr, int k) {
        int n = arr.length, res = 0;
        Map<Integer, Integer> map = new HashMap<>();
        int sum = 0;
        map.put(0,1);
        for (int i = 0; i < n; i++) {

            sum = ((sum + arr[i]) % k + k) % k;

            if (map.containsKey(sum)) {
                res += map.get(sum);
            }        
            map.put(sum,map.getOrDefault(sum,0) + 1);
            
        }
        return res;
    }
}