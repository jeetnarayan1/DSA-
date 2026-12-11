import java.util.HashMap;
import java.util.Map;

class Solution {
    public int countOccurence(int[] arr, int k) {
        // code here
        int count = 0;
        int n = arr.length;
        Map<Integer,Integer> map = new HashMap<>();
        
        for(int val : arr){
            map.put(val,map.getOrDefault(val,0)+ 1);
            
        }
        
        for(int val : map.keySet()){
            if(map.get(val) > n/k) count++;
        }
        return count;
    }
}