import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

class Solution {
    public List<List<Integer>> findTriplets(int[] arr) {
        // Your code here
        List<List<Integer>> ans = new ArrayList<>();
        int n = arr.length;
        for(int i = 0; i < n; i++){
            HashMap<Integer,Integer> map = new HashMap<>();
            for(int j = i + 1; j < n; j++){
                int target = -(arr[i] + arr[j]);
                if(map.containsKey(target)){
                    int indx = map.get(target);
                    List<Integer> temp = new ArrayList<>(List.of(i,indx,j));
                   
                    ans.add(temp);
                }
                map.putIfAbsent(arr[j],j);
            }
        }
        return ans;
    }
}