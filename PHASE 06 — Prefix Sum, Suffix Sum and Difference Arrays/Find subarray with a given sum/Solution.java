import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

class Solution {
    static ArrayList<Integer> subarraySum(int[] arr, int k) {
        // code here
        Map<Long, Integer> map = new HashMap<>();
        long currSum = 0;
        int n = arr.length;
        
        map.put(0L,-1);
        for(int i = 0; i < n; i++){

            currSum += arr[i];
            
            long needed = currSum - k;
            if(map.containsKey(needed)){ 
                int start = map.get(needed) + 2;
                int end = i + 1;
                return new ArrayList<Integer>(Arrays.asList(start,end));
            }    
            if(!map.containsKey(currSum)) map.put(currSum,i);
        }
        return new ArrayList<Integer>(Arrays.asList(-1));
    }
}