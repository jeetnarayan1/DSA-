
import java.util.HashMap;

class Solution {
    int countPairs(int arr[], int target) {
        // code here
        int count = 0;
        HashMap<Integer,Integer> map = new HashMap<>();
        
        for(int ele : arr){
            if(map.containsKey(target - ele)) 
                count += map.get(target- ele);
                
            map.put(ele,map.getOrDefault(ele,0) + 1);
        }
        return count;
    }
}
