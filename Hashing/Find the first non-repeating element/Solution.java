
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int firstNonRepeating(int[] arr) {
        // code here
        Map<Integer,Integer> map = new HashMap<>();
        for(int ele : arr){
            map.put(ele,map.getOrDefault(ele,0) + 1);
        }
        
        for(int ele : arr){
            if(map.get(ele) == 1) return ele;
            
        }
        return 0;
    }
}
