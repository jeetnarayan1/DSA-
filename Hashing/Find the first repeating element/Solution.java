
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int firstRepeated(int[] arr) {
        // code here
        Map<Integer,Integer> map = new HashMap<>();
        int n = arr.length;
        int first = Integer.MAX_VALUE;
        for(int i = 0; i < n; i++){
            if(!map.isEmpty() && map.containsKey(arr[i])){
                first = Math.min(first,map.get(arr[i]));
            }
            else map.put(arr[i],i+1);
        }
        return first != Integer.MAX_VALUE ? first : -1;
    }
}
