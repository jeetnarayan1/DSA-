import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> getSubArrays(int[] arr) {
        // code here
        List<List<Integer>> ans = new ArrayList<>();
        
        int n = arr.length;
        
        for(int i = 0; i < n; i++){
            for(int j = i; j < n; j++){
                List<Integer> result = new ArrayList<>();
                for(int k = i; k <= j; k++){
                    result.add(arr[k]);
                }
                ans.add(result);
            }
        }
        return ans;
    }
}