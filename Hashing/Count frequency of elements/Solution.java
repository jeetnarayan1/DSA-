
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

class Solution {
    public ArrayList<ArrayList<Integer>> countFreq(int[] arr) {
        // code here
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        
        Map<Integer,Integer> map = new HashMap<>();
        
        for(int ele : arr){
            map.put(ele,map.getOrDefault(ele,0) + 1);
        }
        
        for(Map.Entry<Integer,Integer> entry : map.entrySet()){
            ArrayList<Integer> temp = new ArrayList<>();
            
            temp.add(entry.getKey());
            temp.add(entry.getValue());
            ans.add(temp);
        }
        return ans;
    }
}