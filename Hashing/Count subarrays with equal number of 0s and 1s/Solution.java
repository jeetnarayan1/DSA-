import java.util.HashMap;
import java.util.Map;

class Solution {
    public int countSubarray(int[] arr) {
        // code here
        Map<Integer,Integer> map = new HashMap<>();
        int currSum = 0;
        map.put(0,1);
        int count = 0;
        
        for(int ele : arr){
            
            currSum += (ele == 0) ? -1:1;
            
            count += map.getOrDefault(currSum,0);
            
            map.put(currSum,map.getOrDefault(currSum,0) + 1);
        }
        return count;
    }
}