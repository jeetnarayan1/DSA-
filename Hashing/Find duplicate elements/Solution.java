
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

class Solution {
    public ArrayList<Integer> findDuplicates(int[] arr) {
        // code here
        Map<Integer,Integer> map = new HashMap<>();
        ArrayList<Integer> ans = new ArrayList<>();
        
        for(int ele : arr){
            map.put(ele,map.getOrDefault(ele,0) + 1);
            if(map.get(ele) == 2) ans.add(ele);
        }
        return ans;
    }
}